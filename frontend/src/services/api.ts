import axios from 'axios';
import type { TimetableEntry, Student } from '../types';

const API_BASE_URL = '/api/faculty';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
  withCredentials: true, // Include cookies in requests
});

export const facultyApi = {
  getTimetable: async (facultyId: number): Promise<TimetableEntry[]> => {
    const response = await api.get<TimetableEntry[]>(`/${facultyId}/timetable`);
    return response.data;
  },

  getStudentsByCourse: async (facultyId: number, courseId: number): Promise<Student[]> => {
    const response = await api.get<Student[]>(`/${facultyId}/courses/${courseId}/students`);
    return response.data;
  },

  signout: async (): Promise<void> => {
    await axios.post('/api/oauth/signout', {}, { withCredentials: true });
  },
};

