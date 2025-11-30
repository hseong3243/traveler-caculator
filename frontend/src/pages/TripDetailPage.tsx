import { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import DateList from '../components/DateList';
import './TripDetailPage.css';

interface Traveler {
  id: string;
  name: string;
  budget: number;
}

function TripDetailPage() {
  const { tripId } = useParams<{ tripId: string }>();
  const [tripName, setTripName] = useState('');
  const [startDate, setStartDate] = useState<Date | null>(null);
  const [endDate, setEndDate] = useState<Date | null>(null);
  const [selectedDate, setSelectedDate] = useState<Date | null>(null);
  const [travelers, setTravelers] = useState<Traveler[]>([]);
  const [showAddForm, setShowAddForm] = useState(false);
  const [newTravelerName, setNewTravelerName] = useState('');
  const [newTravelerBudget, setNewTravelerBudget] = useState('');

  // TODO: API로 여행 정보 가져오기
  useEffect(() => {
    // 임시 데이터
    setTripName('도쿄 여행');
    setStartDate(new Date(2024, 11, 1));
    setEndDate(new Date(2024, 11, 5));
  }, [tripId]);

  const handleShare = async () => {
    const url = `${window.location.origin}/trips/${tripId}`;
    try {
      await navigator.clipboard.writeText(url);
      alert('여행 링크가 클립보드에 복사되었습니다!');
    } catch (err) {
      console.error('클립보드 복사 실패:', err);
      alert('링크 복사에 실패했습니다.');
    }
  };

  const handleAddTraveler = () => {
    if (!newTravelerName.trim()) {
      alert('여행자 이름을 입력해주세요.');
      return;
    }

    const budget = parseInt(newTravelerBudget) || 0;
    if (budget < 0) {
      alert('예산은 0 이상이어야 합니다.');
      return;
    }

    const newTraveler: Traveler = {
      id: Date.now().toString(),
      name: newTravelerName.trim(),
      budget,
    };

    setTravelers([...travelers, newTraveler]);
    setNewTravelerName('');
    setNewTravelerBudget('');
    setShowAddForm(false);
  };

  return (
    <div className="page-container">
      <div className="trip-detail-header">
        <h1 className="trip-detail-title">{tripName}</h1>
        <button className="share-button" onClick={handleShare}>
          공유하기
        </button>
      </div>

      {startDate && endDate && (
        <div className="trip-detail-content">
          <section className="trip-dates-section">
            <h2 className="section-title">여행 일정</h2>
            <DateList
              startDate={startDate}
              endDate={endDate}
              selectedDate={selectedDate}
              onDateSelect={setSelectedDate}
            />
          </section>

          <section className="travelers-section">
            <div className="section-header">
              <h2 className="section-title">여행자</h2>
              <button
                className="add-traveler-button"
                onClick={() => setShowAddForm(!showAddForm)}
              >
                {showAddForm ? '−' : '+'}
              </button>
            </div>

            {showAddForm && (
              <div className="add-traveler-form">
                <input
                  type="text"
                  className="input-field"
                  placeholder="이름"
                  value={newTravelerName}
                  onChange={(e) => setNewTravelerName(e.target.value)}
                />
                <input
                  type="number"
                  className="input-field"
                  placeholder="예산 (원)"
                  value={newTravelerBudget}
                  onChange={(e) => setNewTravelerBudget(e.target.value)}
                  min="0"
                />
                <button
                  className="button-primary"
                  onClick={handleAddTraveler}
                >
                  추가
                </button>
              </div>
            )}

            <div className="travelers-list">
              {travelers.length === 0 ? (
                <p className="empty-message">아직 여행자가 없습니다.</p>
              ) : (
                travelers.map((traveler) => (
                  <div key={traveler.id} className="traveler-item">
                    <div className="traveler-info">
                      <span className="traveler-name">{traveler.name}</span>
                      <span className="traveler-budget">
                        {traveler.budget.toLocaleString()}원
                      </span>
                    </div>
                  </div>
                ))
              )}
            </div>
          </section>
        </div>
      )}
    </div>
  );
}

export default TripDetailPage;
