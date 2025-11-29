import { useState } from 'react';
import './DateRangePicker.css';

interface DateRange {
  startDate: Date | null;
  endDate: Date | null;
}

interface DateRangePickerProps {
  value: DateRange;
  onChange: (range: DateRange) => void;
}

function DateRangePicker({ value, onChange }: DateRangePickerProps) {
  const [currentYear, setCurrentYear] = useState(new Date().getFullYear());
  const [currentMonth, setCurrentMonth] = useState(new Date().getMonth());

  const daysInMonth = new Date(currentYear, currentMonth + 1, 0).getDate();
  const firstDayOfMonth = new Date(currentYear, currentMonth, 1).getDay();

  const handleDateClick = (day: number) => {
    const clickedDate = new Date(currentYear, currentMonth, day);

    if (!value.startDate || (value.startDate && value.endDate)) {
      // 처음 선택하거나, 이미 범위가 선택되어 있으면 새로 시작
      onChange({ startDate: clickedDate, endDate: null });
    } else {
      // 시작일만 선택되어 있으면 종료일 설정
      if (clickedDate < value.startDate) {
        onChange({ startDate: clickedDate, endDate: value.startDate });
      } else {
        onChange({ startDate: value.startDate, endDate: clickedDate });
      }
    }
  };

  const isDateInRange = (day: number): boolean => {
    if (!value.startDate) return false;

    const currentDate = new Date(currentYear, currentMonth, day);

    if (!value.endDate) {
      return currentDate.toDateString() === value.startDate.toDateString();
    }

    return currentDate >= value.startDate && currentDate <= value.endDate;
  };

  const isStartDate = (day: number): boolean => {
    if (!value.startDate) return false;
    const currentDate = new Date(currentYear, currentMonth, day);
    return currentDate.toDateString() === value.startDate.toDateString();
  };

  const isEndDate = (day: number): boolean => {
    if (!value.endDate) return false;
    const currentDate = new Date(currentYear, currentMonth, day);
    return currentDate.toDateString() === value.endDate.toDateString();
  };

  const prevMonth = () => {
    if (currentMonth === 0) {
      setCurrentMonth(11);
      setCurrentYear(currentYear - 1);
    } else {
      setCurrentMonth(currentMonth - 1);
    }
  };

  const nextMonth = () => {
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

    // 빈 칸 추가 (이전 달 날짜)
    for (let i = 0; i < firstDayOfMonth; i++) {
      days.push(<div key={`empty-${i}`} className="calendar-day empty" />);
    }

    // 실제 날짜
    for (let day = 1; day <= daysInMonth; day++) {
      const inRange = isDateInRange(day);
      const isStart = isStartDate(day);
      const isEnd = isEndDate(day);

      days.push(
        <button
          key={day}
          className={`calendar-day ${inRange ? 'in-range' : ''} ${isStart ? 'start' : ''} ${isEnd ? 'end' : ''}`}
          onClick={() => handleDateClick(day)}
        >
          {day}
        </button>
      );
    }

    return days;
  };

  return (
    <div className="date-range-picker">
      <div className="calendar-header">
        <button className="calendar-nav" onClick={prevMonth}>
          ‹
        </button>
        <div className="calendar-title">
          {currentYear}년 {monthNames[currentMonth]}
        </div>
        <button className="calendar-nav" onClick={nextMonth}>
          ›
        </button>
      </div>

      <div className="calendar-weekdays">
        {dayNames.map((day) => (
          <div key={day} className="weekday">
            {day}
          </div>
        ))}
      </div>

      <div className="calendar-days">
        {renderDays()}
      </div>
    </div>
  );
}

export default DateRangePicker;
