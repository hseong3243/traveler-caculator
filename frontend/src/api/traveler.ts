import axiosInstance from './axios';
import type {
  ApiResponse,
  Traveler,
  CreateTravelerRequest,
  UpdateTravelerRequest,
  SearchTravelerRequest
} from './types';

/**
 * 여행자를 생성합니다.
 */
export const createTraveler = async (request: CreateTravelerRequest): Promise<Traveler> => {
  const response = await axiosInstance.post<ApiResponse<Traveler>>('/api/v1/travelers', request);
  return response.data.data;
};

/**
 * 여행자 목록을 조회합니다.
 */
export const searchTravelers = async (params: SearchTravelerRequest): Promise<Traveler[]> => {
  const response = await axiosInstance.get<ApiResponse<Traveler[]>>('/api/v1/travelers', { params });
  return response.data.data;
};

/**
 * 여행자를 수정합니다.
 */
export const updateTraveler = async (travelerId: string, request: UpdateTravelerRequest): Promise<void> => {
  await axiosInstance.patch(`/api/v1/travelers/${travelerId}`, request);
};
