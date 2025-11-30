import { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import DateList from '../components/DateList';
import { getTrip, searchTravelers, createTraveler, updateTraveler, createActivity, searchActivities, updateActivity, deleteActivity } from '../api';
import './TripDetailPage.css';

interface Traveler {
  id: string;
  name: string;
  budget: number;
  remainingBudget?: number;
}

interface Activity {
  id: string;
  name: string;
  activityDate: string;
  amount?: number;
  expenses: {
    id: string;
    amount: number;
    travelerName: string;
  }[];
}

type TabType = 'travelers' | 'activities';

function TripDetailPage() {
  const { tripId } = useParams<{ tripId: string }>();
  const [tripName, setTripName] = useState('');
  const [startDate, setStartDate] = useState<Date | null>(null);
  const [endDate, setEndDate] = useState<Date | null>(null);
  const [selectedDate, setSelectedDate] = useState<Date | null>(null);
  const [activeTab, setActiveTab] = useState<TabType>('travelers');
  const [travelers, setTravelers] = useState<Traveler[]>([]);
  const [activities, setActivities] = useState<Activity[]>([]);
  const [showAddForm, setShowAddForm] = useState(false);
  const [newTravelerName, setNewTravelerName] = useState('');
  const [newTravelerBudget, setNewTravelerBudget] = useState('');
  const [showAddActivityForm, setShowAddActivityForm] = useState(false);
  const [newActivityName, setNewActivityName] = useState('');
  const [newActivityAmount, setNewActivityAmount] = useState('');
  const [editingActivityId, setEditingActivityId] = useState<string | null>(null);
  const [editingExpenses, setEditingExpenses] = useState<{ [expenseId: string]: number }>({});
  const [isLoading, setIsLoading] = useState(true);

  // 여행 정보 및 여행자 목록 가져오기
  useEffect(() => {
    const fetchTripData = async () => {
      if (!tripId) return;

      setIsLoading(true);
      try {
        // 여행 정보 조회
        const trip = await getTrip(tripId);
        setTripName(trip.name);
        setStartDate(new Date(trip.startDate));
        setEndDate(new Date(trip.endDate));

        // 여행자 목록 조회
        const travelerList = await searchTravelers({ tripId });
        setTravelers(travelerList);

        // 활동 목록 조회
        const activityList = await searchActivities({ tripId });
        setActivities(activityList);
      } catch (error) {
        console.error('여행 정보 조회 실패:', error);
        alert('여행 정보를 불러오는데 실패했습니다.');
      } finally {
        setIsLoading(false);
      }
    };

    fetchTripData();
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

  const handleAddTraveler = async () => {
    if (!tripId) return;

    if (!newTravelerName.trim()) {
      alert('여행자 이름을 입력해주세요.');
      return;
    }

    const budget = parseInt(newTravelerBudget) || 0;
    if (budget < 0) {
      alert('예산은 0 이상이어야 합니다.');
      return;
    }

    try {
      // 여행자 생성 API 호출
      const createdTraveler = await createTraveler({
        name: newTravelerName.trim(),
        tripId,
      });

      // 예산이 0이 아니면 수정 API 호출
      if (budget > 0) {
        await updateTraveler(createdTraveler.id, { budget });
      }

      // 여행자 목록 다시 조회
      const updatedTravelers = await searchTravelers({ tripId });
      setTravelers(updatedTravelers);

      // 폼 초기화
      setNewTravelerName('');
      setNewTravelerBudget('');
      setShowAddForm(false);
    } catch (error) {
      console.error('여행자 추가 실패:', error);
      alert('여행자 추가에 실패했습니다. 다시 시도해주세요.');
    }
  };

  const handleAddActivity = async () => {
    if (!selectedDate || !tripId) return;

    if (!newActivityName.trim()) {
      alert('활동 이름을 입력해주세요.');
      return;
    }

    const amount = parseInt(newActivityAmount);
    if (!amount || amount <= 0) {
      alert('지출 금액을 입력해주세요.');
      return;
    }

    try {
      // 활동 생성 API 호출
      await createActivity({
        name: newActivityName.trim(),
        amount,
        activityDate: selectedDate.toISOString(),
        tripId,
      });

      // 활동 목록 다시 조회
      const updatedActivities = await searchActivities({ tripId });
      setActivities(updatedActivities);

      // 폼 초기화
      setNewActivityName('');
      setNewActivityAmount('');
      setShowAddActivityForm(false);
    } catch (error) {
      console.error('활동 추가 실패:', error);
      alert('활동 추가에 실패했습니다. 다시 시도해주세요.');
    }
  };

  const handleActivityClick = (activity: Activity) => {
    setEditingActivityId(activity.id);
    // 현재 지출 금액들을 editingExpenses에 저장
    const expensesMap: { [expenseId: string]: number } = {};
    activity.expenses.forEach(expense => {
      expensesMap[expense.id] = expense.amount;
    });
    setEditingExpenses(expensesMap);
  };

  const handleExpenseChange = (expenseId: string, amount: number) => {
    setEditingExpenses(prev => ({
      ...prev,
      [expenseId]: amount,
    }));
  };

  const handleUpdateActivity = async (activity: Activity) => {
    if (!tripId) return;

    try {
      // 수정된 지출 금액들을 배열로 변환
      const expenses = activity.expenses.map(expense => ({
        expenseId: expense.id,
        amount: editingExpenses[expense.id] ?? expense.amount,
      }));

      // 활동 수정 API 호출
      await updateActivity(activity.id, { expenses });

      // 활동 목록 다시 조회
      const updatedActivities = await searchActivities({ tripId });
      setActivities(updatedActivities);

      // 수정 모드 종료
      setEditingActivityId(null);
      setEditingExpenses({});
    } catch (error) {
      console.error('활동 수정 실패:', error);
      alert('활동 수정에 실패했습니다. 다시 시도해주세요.');
    }
  };

  const handleDeleteActivity = async (activity: Activity) => {
    if (!tripId) return;

    // 삭제 확인
    const confirmed = window.confirm(`"${activity.name}" 활동을 삭제하시겠습니까?`);
    if (!confirmed) return;

    try {
      // 활동 삭제 API 호출
      await deleteActivity(activity.id);

      // 활동 목록 다시 조회
      const updatedActivities = await searchActivities({ tripId });
      setActivities(updatedActivities);

      // 수정 모드였다면 종료
      if (editingActivityId === activity.id) {
        setEditingActivityId(null);
        setEditingExpenses({});
      }
    } catch (error) {
      console.error('활동 삭제 실패:', error);
      alert('활동 삭제에 실패했습니다. 다시 시도해주세요.');
    }
  };

  const calculateExpensesSum = (activity: Activity) => {
    return activity.expenses.reduce((sum, expense) => {
      const amount = editingActivityId === activity.id
        ? (editingExpenses[expense.id] ?? expense.amount)
        : expense.amount;
      return sum + amount;
    }, 0);
  };

  const getExpenseDifference = (activity: Activity) => {
    const sum = calculateExpensesSum(activity);
    return sum - (activity.amount ?? 0);
  };

  // 활동을 날짜별로 그룹화
  const groupActivitiesByDate = () => {
    const grouped: { [key: string]: Activity[] } = {};

    const filteredActivities = selectedDate
      ? activities.filter(activity => {
          const activityDate = new Date(activity.activityDate);
          return activityDate.toDateString() === selectedDate.toDateString();
        })
      : activities;

    filteredActivities.forEach(activity => {
      const date = new Date(activity.activityDate).toDateString();
      if (!grouped[date]) {
        grouped[date] = [];
      }
      grouped[date].push(activity);
    });

    return Object.entries(grouped).sort(([dateA], [dateB]) =>
      new Date(dateA).getTime() - new Date(dateB).getTime()
    );
  };

  const formatDateHeader = (dateString: string) => {
    const date = new Date(dateString);
    return `${date.getMonth() + 1}월 ${date.getDate()}일`;
  };

  // 특정 날짜의 총 지출 금액 계산
  const calculateDailyTotal = (dateActivities: Activity[]) => {
    return dateActivities.reduce((sum, activity) => sum + (activity.amount ?? 0), 0);
  };

  // 특정 날짜의 여행자별 지출 금액 계산
  const calculateDailyTravelerExpenses = (dateActivities: Activity[]) => {
    const travelerExpenses: { [travelerName: string]: number } = {};

    dateActivities.forEach(activity => {
      activity.expenses.forEach(expense => {
        if (!travelerExpenses[expense.travelerName]) {
          travelerExpenses[expense.travelerName] = 0;
        }
        travelerExpenses[expense.travelerName] += expense.amount;
      });
    });

    return travelerExpenses;
  };

  if (isLoading) {
    return (
      <div className="page-container">
        <div className="loading-message">여행 정보를 불러오는 중...</div>
      </div>
    );
  }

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

          <div className="tab-selector">
            <button
              className={`tab-button ${activeTab === 'travelers' ? 'active' : ''}`}
              onClick={() => setActiveTab('travelers')}
            >
              여행자
            </button>
            <button
              className={`tab-button ${activeTab === 'activities' ? 'active' : ''}`}
              onClick={() => setActiveTab('activities')}
            >
              활동
            </button>
          </div>

          {activeTab === 'travelers' ? (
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
                        <div className="traveler-budget-info">
                          <span className="traveler-budget">
                            예산: {traveler.budget.toLocaleString()}원
                          </span>
                          {traveler.remainingBudget !== undefined && (
                            <span className="traveler-remaining">
                              남은 예산: {traveler.remainingBudget.toLocaleString()}원
                            </span>
                          )}
                        </div>
                      </div>
                    </div>
                  ))
                )}
              </div>
            </section>
          ) : (
            <section className="activities-section">
              <div className="section-header">
                <h2 className="section-title">활동</h2>
                {selectedDate && (
                  <button
                    className="add-activity-button"
                    onClick={() => setShowAddActivityForm(!showAddActivityForm)}
                  >
                    {showAddActivityForm ? '−' : '+'}
                  </button>
                )}
              </div>

              {showAddActivityForm && selectedDate && (
                <div className="add-activity-form">
                  <input
                    type="text"
                    className="input-field"
                    placeholder="활동 이름"
                    value={newActivityName}
                    onChange={(e) => setNewActivityName(e.target.value)}
                  />
                  <input
                    type="number"
                    className="input-field"
                    placeholder="지출 금액 (원)"
                    value={newActivityAmount}
                    onChange={(e) => setNewActivityAmount(e.target.value)}
                    min="1"
                  />
                  <button
                    className="button-primary"
                    onClick={handleAddActivity}
                  >
                    추가
                  </button>
                </div>
              )}

              {groupActivitiesByDate().length === 0 ? (
                <p className="empty-message">
                  {selectedDate
                    ? '선택한 날짜에 활동이 없습니다.'
                    : '아직 활동이 없습니다.'}
                </p>
              ) : (
                <div className="activities-list">
                  {groupActivitiesByDate().map(([dateString, dateActivities]) => {
                    const dailyTotal = calculateDailyTotal(dateActivities);
                    const travelerExpenses = calculateDailyTravelerExpenses(dateActivities);

                    return (
                      <div key={dateString} className="activity-date-group">
                        <div className="activity-date-header">
                          <h3 className="activity-date-title">
                            {formatDateHeader(dateString)}
                          </h3>
                          <div className="activity-date-summary">
                            <div className="daily-total">
                              총 지출: {dailyTotal.toLocaleString()}원
                            </div>
                            <div className="daily-traveler-expenses">
                              {Object.entries(travelerExpenses).map(([travelerName, amount]) => (
                                <span key={travelerName} className="traveler-expense-item">
                                  {travelerName}: {amount.toLocaleString()}원
                                </span>
                              ))}
                            </div>
                          </div>
                        </div>
                        {dateActivities.map((activity) => {
                        const isEditing = editingActivityId === activity.id;
                        const difference = getExpenseDifference(activity);
                        const hasError = isEditing && difference !== 0;

                        return (
                          <div key={activity.id} className="activity-item">
                            <div className="activity-header-wrapper">
                              <div
                                className="activity-header"
                                onClick={() => !isEditing && handleActivityClick(activity)}
                                style={{ cursor: isEditing ? 'default' : 'pointer' }}
                              >
                                <div className="activity-name">{activity.name}</div>
                                <div className={`activity-total ${hasError ? 'error' : ''}`}>
                                  {(activity.amount ?? 0).toLocaleString()}원
                                  {hasError && (
                                    <span className="difference-indicator">
                                      ({difference > 0 ? '+' : ''}{difference.toLocaleString()})
                                    </span>
                                  )}
                                </div>
                              </div>
                              {!isEditing && (
                                <button
                                  className="delete-activity-button"
                                  onClick={(e) => {
                                    e.stopPropagation();
                                    handleDeleteActivity(activity);
                                  }}
                                  title="활동 삭제"
                                >
                                  ×
                                </button>
                              )}
                            </div>
                            <div className="activity-expenses">
                              {activity.expenses.map((expense) => (
                                <div key={expense.id} className="expense-item">
                                  <span className="expense-traveler">{expense.travelerName}</span>
                                  {isEditing ? (
                                    <input
                                      type="number"
                                      className="expense-input"
                                      value={editingExpenses[expense.id] ?? expense.amount}
                                      onChange={(e) => handleExpenseChange(expense.id, parseInt(e.target.value) || 0)}
                                      min="0"
                                    />
                                  ) : (
                                    <span className="expense-amount">
                                      {expense.amount.toLocaleString()}원
                                    </span>
                                  )}
                                </div>
                              ))}
                            </div>
                            {isEditing && (
                              <div className="activity-actions">
                                <button
                                  className="button-primary"
                                  onClick={() => handleUpdateActivity(activity)}
                                >
                                  완료
                                </button>
                                <button
                                  className="button-secondary"
                                  onClick={() => {
                                    setEditingActivityId(null);
                                    setEditingExpenses({});
                                  }}
                                >
                                  취소
                                </button>
                              </div>
                            )}
                          </div>
                        );
                      })}
                    </div>
                    );
                  })}
                </div>
              )}
            </section>
          )}
        </div>
      )}
    </div>
  );
}

export default TripDetailPage;
