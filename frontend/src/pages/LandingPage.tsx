import { useNavigate } from 'react-router-dom';
import './LandingPage.css';

function LandingPage() {
  const navigate = useNavigate();

  const handleCreateTrip = () => {
    navigate('/create-trip');
  };

  return (
    <div className="landing-page">
      <header className="landing-header">
        <h1 className="app-title">여행자의 계산기</h1>
      </header>

      <main className="landing-content">
        <button
          className="create-trip-button"
          onClick={handleCreateTrip}
        >
          여행 생성하기
        </button>
      </main>

      <footer />
    </div>
  );
}

export default LandingPage;
