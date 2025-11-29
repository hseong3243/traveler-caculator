import axiosInstance from './axios';
import type { ApiResponse, Trip, CreateTripRequest } from './types';

/**
 * 여행을 생성합니다.
 */
export const createTrip = async (request: CreateTripRequest): Promise<Trip> => {
  const response = await axiosInstance.post<ApiResponse<Trip>>('/api/v1/trips', request);
  return response.data.data;
};

/**
 * 여행을 조회합니다.
 */
export const getTrip = async (tripId: string): Promise<Trip> => {
  const response = await axiosInstance.get<ApiResponse<Trip>>(`/api/v1/trips/${tripId}`);
  return response.data.data;
};
