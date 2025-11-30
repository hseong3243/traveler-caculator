import axiosInstance from './axios';
import type {
  ApiResponse,
  Activity,
  CreateActivityRequest,
  UpdateActivityRequest,
  SearchActivityRequest
} from './types';

/**
 * 활동을 생성합니다.
 */
export const createActivity = async (request: CreateActivityRequest): Promise<Activity> => {
  const response = await axiosInstance.post<ApiResponse<Activity>>('/api/v1/activities', request);
  return response.data.data;
};

/**
 * 활동을 조회합니다.
 */
export const getActivity = async (activityId: string): Promise<Activity> => {
  const response = await axiosInstance.get<ApiResponse<Activity>>(`/api/v1/activities/${activityId}`);
  return response.data.data;
};

/**
 * 활동 목록을 조회합니다.
 */
export const searchActivities = async (params: SearchActivityRequest): Promise<Activity[]> => {
  const response = await axiosInstance.get<ApiResponse<Activity[]>>('/api/v1/activities', { params });
  return response.data.data;
};

/**
 * 활동을 수정합니다.
 */
export const updateActivity = async (activityId: string, request: UpdateActivityRequest): Promise<void> => {
  await axiosInstance.patch(`/api/v1/activities/${activityId}`, request);
};

/**
 * 활동을 삭제합니다.
 */
export const deleteActivity = async (activityId: string): Promise<void> => {
  await axiosInstance.delete(`/api/v1/activities/${activityId}`);
};
