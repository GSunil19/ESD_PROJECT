import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import { useState, useEffect } from 'react';
import Login from './components/Login';
import Timetable from './components/Timetable';
import { facultyApi } from './services/api';
import type { FacultyInfo } from './types';

function App() {
  const [faculty, setFaculty] = useState<FacultyInfo | null>(() => {
    const saved = localStorage.getItem('faculty');
    return saved ? JSON.parse(saved) : null;
  });

  useEffect(() => {
    if (faculty) {
      localStorage.setItem('faculty', JSON.stringify(faculty));
    } else {
      localStorage.removeItem('faculty');
    }
  }, [faculty]);

  const handleLogin = (facultyInfo: FacultyInfo) => {
    setFaculty(facultyInfo);
  };

  const handleLogout = async () => {
    try {
      await facultyApi.signout();
    } catch (error) {
      console.error('Logout error:', error);
    } finally {
      setFaculty(null);
      window.location.href = '/login';
    }
  };

  return (
    <Router>
      <Routes>
        <Route
          path="/login"
          element={
            faculty ? <Navigate to="/timetable" replace /> : <Login onLogin={handleLogin} />
          }
        />
        <Route
          path="/timetable"
          element={
            faculty ? (
              <Timetable faculty={faculty} onLogout={handleLogout} />
            ) : (
              <Navigate to="/login" replace />
            )
          }
        />
        <Route path="/" element={<Navigate to="/login" replace />} />
      </Routes>
    </Router>
  );
}

export default App;

