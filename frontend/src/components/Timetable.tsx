import { useState, useEffect } from 'react';
import { facultyApi } from '../services/api';
import StudentList from './StudentList';
import type { FacultyInfo, TimetableEntry, Student } from '../types';

interface TimetableProps {
  faculty: FacultyInfo;
  onLogout: () => void;
}

const Timetable = ({ faculty, onLogout }: TimetableProps) => {
  const [timetable, setTimetable] = useState<TimetableEntry[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [selectedCourse, setSelectedCourse] = useState<number | null>(null);
  const [students, setStudents] = useState<Student[]>([]);
  const [loadingStudents, setLoadingStudents] = useState(false);
  const [showStudentModal, setShowStudentModal] = useState(false);

  useEffect(() => {
    loadTimetable();
  }, []);

  const loadTimetable = async () => {
    try {
      setLoading(true);
      const data = await facultyApi.getTimetable(faculty.employeeId);
      setTimetable(data);
    } catch (err: any) {
      setError('Failed to load timetable. Please try again.');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const handleCourseClick = async (courseId: number) => {
    try {
      setLoadingStudents(true);
      setSelectedCourse(courseId);
      const studentData = await facultyApi.getStudentsByCourse(faculty.employeeId, courseId);
      setStudents(studentData);
      setShowStudentModal(true);
    } catch (err: any) {
      setError('Failed to load students. Please try again.');
      console.error(err);
    } finally {
      setLoadingStudents(false);
    }
  };

  const closeStudentModal = () => {
    setShowStudentModal(false);
    setSelectedCourse(null);
    setStudents([]);
  };

  // Group timetable entries by course
  const groupedTimetable = timetable.reduce((acc, entry) => {
    const key = entry.courseId;
    if (!acc[key]) {
      acc[key] = {
        courseId: entry.courseId,
        courseCode: entry.courseCode,
        courseName: entry.courseName,
        year: entry.year,
        term: entry.term,
        credits: entry.credits,
        specialisations: entry.specialisations,
        schedules: [],
      };
    }
    acc[key].schedules.push({
      day: entry.day,
      time: entry.time,
      room: entry.room,
    });
    return acc;
  }, {} as Record<number, {
    courseId: number;
    courseCode: string;
    courseName: string;
    year: number;
    term: string;
    credits: number;
    specialisations: string[];
    schedules: Array<{ day: string; time: string; room: string }>;
  }>);

  const courses = Object.values(groupedTimetable);

  return (
    <div className="min-h-screen bg-gray-50">
      {/* Header */}
      <header className="bg-white shadow-sm border-b">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-4">
          <div className="flex justify-between items-center">
            <div>
              <h1 className="text-2xl font-bold text-gray-800">My Timetable</h1>
              <p className="text-sm text-gray-600 mt-1">
                {faculty.title} - {faculty.department}
              </p>
            </div>
            <div className="flex items-center gap-4">
              <span className="text-sm text-gray-600">
                {faculty.firstName} {faculty.lastName}
              </span>
              <button
                onClick={onLogout}
                className="px-4 py-2 text-sm font-medium text-gray-700 bg-gray-100 hover:bg-gray-200 rounded-lg transition"
              >
                Logout
              </button>
            </div>
          </div>
        </div>
      </header>

      {/* Main Content */}
      <main className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        {loading ? (
          <div className="flex justify-center items-center h-64">
            <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary-600"></div>
          </div>
        ) : error ? (
          <div className="bg-red-50 border border-red-200 text-red-700 px-4 py-3 rounded-lg">
            {error}
          </div>
        ) : courses.length === 0 ? (
          <div className="text-center py-12">
            <p className="text-gray-600">No courses found in your timetable.</p>
          </div>
        ) : (
          <div className="grid gap-6 md:grid-cols-2 lg:grid-cols-3">
            {courses.map((course) => (
              <div
                key={course.courseId}
                className="bg-white rounded-lg shadow-md hover:shadow-lg transition-shadow cursor-pointer border-2 border-transparent hover:border-primary-500"
                onClick={() => handleCourseClick(course.courseId)}
              >
                <div className="p-6">
                  <div className="flex justify-between items-start mb-4">
                    <div>
                      <h3 className="text-lg font-semibold text-gray-800">
                        {course.courseCode}
                      </h3>
                      <p className="text-sm text-gray-600 mt-1">{course.courseName}</p>
                    </div>
                    <span className="px-2 py-1 bg-primary-100 text-primary-700 text-xs font-medium rounded">
                      {course.credits} Credits
                    </span>
                  </div>

                  <div className="space-y-3">
                    {course.schedules.map((schedule, idx) => (
                      <div key={idx} className="flex items-center gap-3 text-sm">
                        <div className="flex-1">
                          <div className="flex items-center gap-2">
                            <span className="font-medium text-gray-700">{schedule.day}</span>
                            <span className="text-gray-500">•</span>
                            <span className="text-gray-600">{schedule.time}</span>
                          </div>
                          <div className="mt-1 flex items-center gap-2">
                            <svg
                              className="w-4 h-4 text-gray-400"
                              fill="none"
                              stroke="currentColor"
                              viewBox="0 0 24 24"
                            >
                              <path
                                strokeLinecap="round"
                                strokeLinejoin="round"
                                strokeWidth={2}
                                d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z"
                              />
                              <path
                                strokeLinecap="round"
                                strokeLinejoin="round"
                                strokeWidth={2}
                                d="M15 11a3 3 0 11-6 0 3 3 0 016 0z"
                              />
                            </svg>
                            <span className="text-gray-600 font-medium">{schedule.room}</span>
                          </div>
                        </div>
                      </div>
                    ))}
                  </div>

                  {course.specialisations.length > 0 && (
                    <div className="mt-4 pt-4 border-t border-gray-200">
                      <p className="text-xs text-gray-500 mb-2">Specializations:</p>
                      <div className="flex flex-wrap gap-2">
                        {course.specialisations.map((spec, idx) => (
                          <span
                            key={idx}
                            className="px-2 py-1 bg-indigo-100 text-indigo-700 text-xs rounded"
                          >
                            {spec}
                          </span>
                        ))}
                      </div>
                    </div>
                  )}

                  <div className="mt-4 pt-4 border-t border-gray-200">
                    <p className="text-xs text-gray-500">
                      Year {course.year} • {course.term}
                    </p>
                  </div>
                </div>
              </div>
            ))}
          </div>
        )}
      </main>

      {/* Student List Modal */}
      {showStudentModal && (
        <StudentList
          course={courses.find((c) => c.courseId === selectedCourse)!}
          students={students}
          loading={loadingStudents}
          onClose={closeStudentModal}
        />
      )}
    </div>
  );
};

export default Timetable;

