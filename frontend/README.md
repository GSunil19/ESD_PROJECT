# Faculty Timetable Management - Frontend

React + TypeScript + Tailwind CSS frontend for the Faculty Timetable Management System.

## Features

- ✅ Faculty login with authentication
- ✅ Display timetable with all courses
- ✅ Show course details: schedule, room number, specializations
- ✅ View enrolled students by clicking on a course
- ✅ Modern, responsive UI with Tailwind CSS
- ✅ TypeScript for type safety

## Prerequisites

- Node.js (v18 or higher)
- npm or yarn
- Backend server running on `http://localhost:8080`

## Installation

1. Navigate to the frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

## Running the Application

### Development Mode

```bash
npm run dev
```

The application will start on `http://localhost:3000`

### Build for Production

```bash
npm run build
```

### Preview Production Build

```bash
npm run preview
```

## Project Structure

```
frontend/
├── src/
│   ├── components/       # React components
│   │   ├── Login.tsx     # Login page
│   │   ├── Timetable.tsx # Timetable display
│   │   └── StudentList.tsx # Student list modal
│   ├── services/         # API services
│   │   └── api.ts        # API calls
│   ├── types/            # TypeScript types
│   │   └── index.ts      # Type definitions
│   ├── App.tsx           # Main app component
│   ├── main.tsx          # Entry point
│   └── index.css         # Global styles
├── index.html            # HTML template
├── package.json          # Dependencies
├── tsconfig.json         # TypeScript config
├── tailwind.config.js    # Tailwind config
└── vite.config.ts        # Vite config
```

## Usage

1. **Login**: Use faculty credentials to login
   - Sample: `john.smith@university.edu` / `password123`

2. **View Timetable**: After login, see all courses with:
   - Course code and name
   - Schedule (day, time)
   - Room number
   - Specializations
   - Credits, year, and term

3. **View Students**: Click on any course card to see enrolled students

## API Configuration

The frontend is configured to proxy API requests to `http://localhost:8080` via Vite proxy (see `vite.config.ts`).

If your backend runs on a different port, update the proxy configuration in `vite.config.ts`.

## Technologies

- **React 18** - UI library
- **TypeScript** - Type safety
- **Tailwind CSS** - Styling
- **Vite** - Build tool
- **React Router** - Routing
- **Axios** - HTTP client

