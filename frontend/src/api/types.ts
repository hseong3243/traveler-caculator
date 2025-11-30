// 공통 API 응답 타입
export interface ApiResponse<T> {
  data: T;
}

// Trip 관련 타입
export interface Trip {
  id: string;
  name: string;
  startDate: string;
  endDate: string;
}

export interface CreateTripRequest {
  name: string;
  password?: string;
  startDate: string;
  endDate: string;
}

// Traveler 관련 타입
export interface Traveler {
  id: string;
  name: string;
  budget: number;
  remainingBudget?: number;
}

export interface CreateTravelerRequest {
  name: string;
  tripId: string;
}

export interface UpdateTravelerRequest {
  budget: number;
}

export interface SearchTravelerRequest {
  tripId: string;
}

// Activity 관련 타입
export interface Expense {
  id: string;
  amount: number;
  travelerName: string;
}

export interface Activity {
  id: string;
  name: string;
  activityDate: string;
  amount?: number;
  expenses: Expense[];
}

export interface CreateActivityRequest {
  name: string;
  amount: number;
  activityDate: string;
  tripId: string;
}

export interface UpdateActivityRequest {
  expenses: UpdateExpenseRequest[];
}

export interface UpdateExpenseRequest {
  expenseId: string;
  amount: number;
}

export interface SearchActivityRequest {
  tripId: string;
  activityDate?: string;
}
