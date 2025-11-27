import { useEffect, useState } from 'react';
import { useSearchParams, useNavigate } from 'react-router-dom';
import type { FacultyInfo } from '../types';

interface LoginProps {
  onLogin: (faculty: FacultyInfo) => void;
}

const Login = ({ onLogin }: LoginProps) => {
  const [searchParams] = useSearchParams();
  const navigate = useNavigate();
  const [error, setError] = useState('');

  useEffect(() => {
    const errorParam = searchParams.get('error');
    if (errorParam) {
      setError(decodeURIComponent(errorParam));
    }

    const employeeId = searchParams.get('employeeId');
    if (employeeId) {
      const facultyInfo: FacultyInfo = {
        employeeId: parseInt(employeeId),
        firstName: searchParams.get('firstName') || '',
        lastName: searchParams.get('lastName') || '',
        email: searchParams.get('email') || '',
        title: searchParams.get('title') || '',
        department: searchParams.get('department') || '',
      };
      onLogin(facultyInfo);
      navigate('/timetable', { replace: true });
    }
  }, [searchParams, onLogin, navigate]);

  const handleGoogleLogin = () => {
    window.location.href = 'http://localhost:8080/login';
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-slate-50 via-blue-50 to-slate-100 flex items-center justify-center p-4">
      <div className="bg-white rounded-2xl shadow-2xl w-full max-w-lg p-10 border border-gray-100">
        {/* Logo Section */}
        <div className="text-center mb-10">
          <div className="mb-8 flex justify-center">
            <div className="relative">
              <img 
                src="/assets/iiitb-logo.png" 
                alt="IIIT Bangalore Logo" 
                className="h-32 w-auto mx-auto"
                onError={(e) => {
                  // Fallback to alternative logo sources
                  const target = e.target as HTMLImageElement;
                  const fallbackUrls = [
                    '/assets/iiitb-logo.jpg',
                    '/assets/iiitb-logo.svg',
                    'https://www.iiitb.ac.in/includefiles/userfiles/images/logo/IIITB-Logo.png',
                    'https://www.iiitb.ac.in/images/logo.png'
                  ];
                  let currentIndex = 0;
                  const tryNext = () => {
                    if (currentIndex < fallbackUrls.length) {
                      target.src = fallbackUrls[currentIndex++];
                      target.onerror = tryNext;
                    } else {
                      // Final fallback to styled text
                      target.style.display = 'none';
                      const parent = target.parentElement;
                      if (parent) {
                        parent.innerHTML = `
                          <div class="bg-black rounded-xl p-6 shadow-lg">
                            <div class="text-white font-bold text-center">
                              <div class="text-5xl mb-2">IIIT</div>
                              <div class="text-2xl">Bangalore</div>
                            </div>
                          </div>
                        `;
                      }
                    }
                  };
                  tryNext();
                }}
              />
            </div>
          </div>
          <h1 className="text-3xl font-bold text-[#01519a] mb-3">
            Faculty Portal
          </h1>
          <p className="text-[#838280] text-lg">Sign in to access your timetable and course information</p>
        </div>

        {error && (
          <div className="mb-6 bg-red-50 border-l-4 border-red-500 text-red-700 px-5 py-4 rounded-lg shadow-sm">
            <div className="flex items-center">
              <svg className="w-5 h-5 mr-3 flex-shrink-0" fill="currentColor" viewBox="0 0 20 20">
                <path fillRule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zM8.707 7.293a1 1 0 00-1.414 1.414L8.586 10l-1.293 1.293a1 1 0 101.414 1.414L10 11.414l1.293 1.293a1 1 0 001.414-1.414L11.414 10l1.293-1.293a1 1 0 00-1.414-1.414L10 8.586 8.707 7.293z" clipRule="evenodd" />
              </svg>
              <span className="font-medium">{error}</span>
            </div>
          </div>
        )}

        <button
          onClick={handleGoogleLogin}
          className="w-full bg-white hover:bg-gray-50 text-gray-700 font-semibold py-4 px-6 rounded-xl border-2 border-gray-200 flex items-center justify-center gap-4 shadow-md hover:shadow-lg transition-all duration-200 hover:border-gray-300"
        >
          <svg className="w-6 h-6" viewBox="0 0 24 24">
            <path
              fill="#4285F4"
              d="M22.56 12.25c0-.78-.07-1.53-.2-2.25H12v4.26h5.92c-.26 1.37-1.04 2.53-2.21 3.31v2.77h3.57c2.08-1.92 3.28-4.74 3.28-8.09z"
            />
            <path
              fill="#34A853"
              d="M12 23c2.97 0 5.46-.98 7.28-2.66l-3.57-2.77c-.98.66-2.23 1.06-3.71 1.06-2.86 0-5.29-1.93-6.16-4.53H2.18v2.84C3.99 20.53 7.7 23 12 23z"
            />
            <path
              fill="#FBBC05"
              d="M5.84 14.09c-.22-.66-.35-1.36-.35-2.09s.13-1.43.35-2.09V7.07H2.18C1.43 8.55 1 10.22 1 12s.43 3.45 1.18 4.93l2.85-2.22.81-.62z"
            />
            <path
              fill="#EA4335"
              d="M12 5.38c1.62 0 3.06.56 4.21 1.64l3.15-3.15C17.45 2.09 14.97 1 12 1 7.7 1 3.99 3.47 2.18 7.07l3.66 2.84c.87-2.6 3.3-4.53 6.16-4.53z"
            />
          </svg>
          <span className="text-lg">Sign in with Google</span>
        </button>

        <div className="mt-8 pt-6 border-t border-gray-200 text-center">
          <p className="text-sm text-[#838280]">
            International Institute of Information Technology Bangalore
          </p>
        </div>
      </div>
    </div>
  );
};

export default Login;

