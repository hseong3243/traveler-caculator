# 배포 가이드

여행자의 계산기 애플리케이션 배포 가이드입니다.

## 배포 구성

- **백엔드**: GCP 인스턴스 (Docker Compose)
- **프론트엔드**: Vercel
- **데이터베이스**: MySQL 8.0 (Docker 컨테이너)

## 1. GCP 인스턴스 백엔드 배포

### 1.1 사전 준비

GCP 인스턴스에 Docker와 Docker Compose가 설치되어 있어야 합니다.

```bash
# Docker 설치 확인
docker --version
docker-compose --version
```

### 1.2 방화벽 설정

GCP 콘솔에서 다음 포트를 열어야 합니다:
- **80**: HTTP (백엔드 API)
- **3306**: MySQL (선택사항, 외부 접근 필요시)

### 1.3 코드 배포

```bash
# GCP 인스턴스에 SSH 접속
ssh your-instance

# 저장소 클론 (첫 배포시)
git clone https://github.com/your-username/traveler-calculator.git
cd traveler-calculator

# 코드 업데이트 (재배포시)
git pull origin main
```

### 1.4 환경 변수 설정

`docker-compose.yml` 파일에서 다음 환경 변수를 확인하고 필요시 수정합니다:

```yaml
# app 서비스의 environment 섹션
CORS_ALLOWED_ORIGINS: "http://localhost:5173,https://your-vercel-domain.vercel.app"
```

**Vercel 배포 후** 실제 Vercel 도메인으로 변경해야 합니다.

### 1.5 Docker Compose 실행

```bash
# 백그라운드에서 실행
docker-compose up -d --build

# 로그 확인
docker-compose logs -f

# 실행 중인 컨테이너 확인
docker-compose ps
```

### 1.6 배포 확인

```bash
# 애플리케이션 헬스 체크
curl http://localhost:80/api/health

# 또는 외부에서
curl http://34.187.178.180/api/health
```

### 1.7 중지 및 재시작

```bash
# 중지
docker-compose down

# 재시작 (코드 변경 후)
docker-compose down
docker-compose up -d --build

# 특정 서비스만 재시작
docker-compose restart app
```

## 2. Vercel 프론트엔드 배포

### 2.1 Vercel 프로젝트 설정

1. [Vercel](https://vercel.com)에 로그인
2. "New Project" 클릭
3. GitHub 저장소 연결
4. `traveler-calculator` 저장소 선택

### 2.2 빌드 설정

Vercel 프로젝트 설정에서 다음과 같이 구성:

- **Framework Preset**: Vite
- **Root Directory**: `frontend`
- **Build Command**: `npm run build`
- **Output Directory**: `dist`
- **Install Command**: `npm install`

### 2.3 환경 변수 설정

Vercel 프로젝트 설정 > Environment Variables에서 추가:

- **Key**: `VITE_API_BASE_URL`
- **Value**: `http://34.187.178.180`
- **Environment**: Production

### 2.4 배포

1. "Deploy" 버튼 클릭
2. 배포 완료 후 Vercel 도메인 확인 (예: `https://traveler-calculator.vercel.app`)

### 2.5 CORS 설정 업데이트

Vercel 배포 후 받은 도메인으로 GCP 인스턴스의 `docker-compose.yml` 업데이트:

```bash
# GCP 인스턴스에서
cd traveler-calculator
nano docker-compose.yml
```

`CORS_ALLOWED_ORIGINS`를 실제 Vercel 도메인으로 변경:

```yaml
CORS_ALLOWED_ORIGINS: "https://traveler-calculator.vercel.app"
```

저장 후 재시작:

```bash
docker-compose down
docker-compose up -d
```

## 3. 데이터베이스 관리

### 3.1 MySQL 접속

```bash
# Docker 컨테이너 내부 접속
docker exec -it traveler-calculator-mysql mysql -u root -p
# 비밀번호: root1234

# 데이터베이스 선택
USE traveler_calculator;

# 테이블 확인
SHOW TABLES;
```

### 3.2 데이터 백업

```bash
# 백업 생성
docker exec traveler-calculator-mysql mysqldump -u root -proot1234 traveler_calculator > backup_$(date +%Y%m%d).sql

# 백업 복원
docker exec -i traveler-calculator-mysql mysql -u root -proot1234 traveler_calculator < backup_20250101.sql
```

### 3.3 볼륨 관리

```bash
# 볼륨 확인
docker volume ls

# 볼륨 상세 정보
docker volume inspect traveler-calculator_mysql_data
```

## 4. 트러블슈팅

### 4.1 애플리케이션이 시작되지 않는 경우

```bash
# 로그 확인
docker-compose logs app

# MySQL 헬스 체크 상태 확인
docker-compose ps mysql
```

### 4.2 CORS 에러가 발생하는 경우

1. `docker-compose.yml`의 `CORS_ALLOWED_ORIGINS` 확인
2. Vercel 도메인이 정확히 입력되었는지 확인 (https:// 포함)
3. 애플리케이션 재시작

```bash
docker-compose restart app
```

### 4.3 데이터베이스 연결 실패

```bash
# MySQL 컨테이너 상태 확인
docker-compose ps mysql

# MySQL 로그 확인
docker-compose logs mysql

# 네트워크 확인
docker network ls
docker network inspect traveler-calculator_traveler-network
```

### 4.4 디스크 공간 부족

```bash
# 사용하지 않는 Docker 리소스 정리
docker system prune -a

# 볼륨 정리 (주의: 데이터가 삭제됩니다!)
docker volume prune
```

## 5. 모니터링

### 5.1 로그 확인

```bash
# 전체 로그
docker-compose logs -f

# 애플리케이션 로그만
docker-compose logs -f app

# 최근 100줄
docker-compose logs --tail=100 app
```

### 5.2 리소스 사용량

```bash
# 컨테이너 리소스 사용량
docker stats
```

## 6. 보안 권장사항

1. **MySQL 비밀번호 변경**: 프로덕션 환경에서는 반드시 강력한 비밀번호 사용
2. **HTTPS 설정**: 백엔드에 HTTPS 적용 (Let's Encrypt + Nginx 리버스 프록시 권장)
3. **방화벽 설정**: MySQL 포트(3306)는 외부 접근 차단
4. **정기 백업**: 데이터베이스 정기 백업 스케줄 설정
5. **환경 변수 관리**: `.env` 파일 사용으로 민감 정보 분리

## 7. 업데이트 절차

### 백엔드 업데이트

```bash
cd traveler-calculator
git pull origin main
docker-compose down
docker-compose up -d --build
```

### 프론트엔드 업데이트

1. GitHub에 코드 푸시
2. Vercel이 자동으로 배포 (자동 배포 설정시)
3. 또는 Vercel 대시보드에서 수동 재배포

## 현재 배포 정보

- **GCP IP**: 34.187.178.180
- **백엔드 URL**: http://34.187.178.180
- **데이터베이스**: traveler_calculator
- **Vercel 도메인**: (배포 후 업데이트 필요)
