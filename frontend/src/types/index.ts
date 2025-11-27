export interface LoginResponse {
  employeeId: number;
  firstName: string;
  lastName: string;
  email: string;
  title: string;
  department: string;
  success: boolean;
  message: string;
}

export interface TimetableEntry {
  courseId: number;
  courseCode: string;
  courseName: string;
  year: number;
  term: string;
  credits: number;
  day: string;
  time: string;
  room: string;
  specialisations: string[];
}

export interface Student {
  studentId: number;
  firstName: string;
  lastName: string;
  rollNumber: string;
  email: string;
}

export interface FacultyInfo {
  employeeId: number;
  firstName: string;
  lastName: string;
  email: string;
  title: string;
  department: string;
}

