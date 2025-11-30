import { useState } from 'react';
import './DateList.css';

interface DateListProps {
  startDate: Date;
  endDate: Date;
  selectedDate?: Date | null;
  onDateSelect?: (date: Date) => void;
}

function DateList({ startDate, endDate, selectedDate, onDateSelect }: DateListProps) {
  const [currentMonth, setCurrentMonth] = useState(startDate.getMonth());
  const [currentYear, setCurrentYear] = useState(startDate.getFullYear());

  const getDatesInRange = () => {
    const dates: Date[] = [];
    const current = new Date(startDate);

    while (current <= endDate) {
      dates.push(new Date(current));
      current.setDate(current.getDate() + 1);
    }

    return dates;
  };

  const allDates = getDatesInRange();
  const datesInCurrentMonth = allDates.filter(
    date => date.getMonth() === currentMonth && date.getFullYear() === currentYear
  );

  const firstDayOfMonth = new Date(currentYear, currentMonth, 1).getDay();

  const handleDateClick = (date: Date) => {
    onDateSelect?.(date);
  };

  const isSelectedDate = (date: Date): boolean => {
    if (!selectedDate) return false;
    return date.toDateString() === selectedDate.toDateString();
  };

  const canGoPrev = () => {
    const prevMonth = currentMonth === 0 ? 11 : currentMonth - 1;
    const prevYear = currentMonth === 0 ? currentYear - 1 : currentYear;
    return allDates.some(
      date => date.getMonth() === prevMonth && date.getFullYear() === prevYear
    );
  };

  const canGoNext = () => {
    const nextMonth = currentMonth === 11 ? 0 : currentMonth + 1;
    const nextYear = currentMonth === 11 ? currentYear + 1 : currentYear;
    return allDates.some(
      date => date.getMonth() === nextMonth && date.getFullYear() === nextYear
    );
  };

  const prevMonth = () => {
    if (!canGoPrev()) return;
    if (currentMonth === 0) {
      setCurrentMonth(11);
      setCurrentYear(currentYear - 1);
    } else {
      setCurrentMonth(currentMonth - 1);
    }
  };

  const nextMonth = () => {
    if (!canGoNext()) return;
    if (currentMonth === 11) {
      setCurrentMonth(0);
      setCurrentYear(currentYear + 1);
    } else {
      setCurrentMonth(currentMonth + 1);
    }
  };

  const monthNames = [
    '1월', '2월', '3월', '4월', '5월', '6월',
    '7월', '8월', '9월', '10월', '11월', '12월'
  ];

  const dayNames = ['일', '월', '화', '수', '목', '금', '토'];

  const renderDays = () => {
    const days = [];
    const firstDate = datesInCurrentMonth[0];
    if (!firstDate) return [];

    const startDay = firstDayOfMonth;

    // 빈 칸 추가
    for (let i = 0; i < startDay; i++) {
      days.push(<div key={`empty-${i}`} className="date-list-day empty" />);
    }

    // 실제 날짜 (여행 기간 내의 날짜만)
    datesInCurrentMonth.forEach((date, index) => {
      const isSelected = isSelectedDate(date);

      days.push(
        <button
          key={`date-${index}`}
          className={`date-list-day ${isSelected ? 'selected' : ''}`}
          onClick={() => handleDateClick(date)}
        >
          {date.getDate()}
        </button>
      );
    });

    return days;
  };

  return (
    <div className="date-list">
      <div className="date-list-header">
        <button
          className="date-list-nav"
          onClick={prevMonth}
          disabled={!canGoPrev()}
        >
          ‹
        </button>
        <div className="date-list-title">
          {currentYear}년 {monthNames[currentMonth]}
        </div>
        <button
          className="date-list-nav"
          onClick={nextMonth}
          disabled={!canGoNext()}
        >
          ›
        </button>
      </div>

      <div className="date-list-weekdays">
        {dayNames.map((day) => (
          <div key={day} className="weekday">
            {day}
          </div>
        ))}
      </div>

      <div className="date-list-days">
        {renderDays()}
      </div>
    </div>
  );
}

export default DateList;
