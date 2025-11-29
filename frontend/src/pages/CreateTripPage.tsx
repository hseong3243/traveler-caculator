import { useState } from 'react';
import DateRangePicker from '../components/DateRangePicker';
import './CreateTripPage.css';

interface DateRange {
  startDate: Date | null;
  endDate: Date | null;
}

type Step = 'date' | 'name';

function CreateTripPage() {
  const [step, setStep] = useState<Step>('date');
  const [dateRange, setDateRange] = useState<DateRange>({
    startDate: null,
    endDate: null,
  });
  const [tripName, setTripName] = useState('');

  const handleDateComplete = () => {
    if (dateRange.startDate && dateRange.endDate) {
      setStep('name');
    }
  };

  const handleCreateTrip = () => {
    console.log('여행 생성:', {
      name: tripName,
      startDate: dateRange.startDate,
      endDate: dateRange.endDate,
    });
    // TODO: API 호출
  };

  const isDateRangeValid = dateRange.startDate && dateRange.endDate;
  const isTripNameValid = tripName.trim().length > 0;

  return (
    <div className="page-container">
      {step === 'date' ? (
        <>
          <div className="page-header">
            <h1 className="page-title">여행 날짜 선택</h1>
            <p className="page-description">여행 시작일과 종료일을 선택해주세요</p>
          </div>

          <div className="page-content">
            <DateRangePicker value={dateRange} onChange={setDateRange} />
          </div>

          <div className="page-footer">
            <button
              className="button-primary"
              onClick={handleDateComplete}
              disabled={!isDateRangeValid}
            >
              선택 완료
            </button>
          </div>
        </>
      ) : (
        <>
          <div className="page-header">
            <h1 className="page-title">여행 이름</h1>
            <p className="page-description">여행의 이름은 무엇인가요?</p>
          </div>

          <div className="page-content trip-name-content">
            <input
              type="text"
              className="input-field trip-name-input"
              placeholder="예) 도쿄 여행"
              value={tripName}
              onChange={(e) => setTripName(e.target.value)}
              autoFocus
            />
          </div>

          <div className="page-footer">
            <button
              className="button-primary"
              onClick={handleCreateTrip}
              disabled={!isTripNameValid}
            >
              여행 생성
            </button>
          </div>
        </>
      )}
    </div>
  );
}

export default CreateTripPage;
