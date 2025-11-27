package com.esd.config;

import com.esd.entity.*;
import com.esd.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private FacultyCourseRepository facultyCourseRepository;
    
    @Autowired
    private CourseScheduleRepository courseScheduleRepository;
    
    @Autowired
    private SpecialisationRepository specialisationRepository;
    
    @Autowired
    private SpecialisationCourseRepository specialisationCourseRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private StudentCourseRepository studentCourseRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Check if base data already exists
        if (employeeRepository.count() > 0) {
            System.out.println("Base data already exists. Adding additional students and enrollments...");
            addAdditionalStudentsAndEnrollments();
            return;
        }
        
        System.out.println("Loading initial data...");
        
        // 1. Create Employees (Faculty) - Emails must start with "faculty." for OAuth
        Employee faculty1 = new Employee("John", "Smith", "faculty.john.smith@university.edu", "password123", "Professor", "Computer Science");
        Employee faculty2 = new Employee("Sarah", "Johnson", "faculty.sarah.johnson@university.edu", "password123", "Associate Professor", "Mathematics");
        Employee faculty3 = new Employee("Michael", "Brown", "faculty.michael.brown@university.edu", "password123", "Assistant Professor", "Physics");
        Employee faculty4 = new Employee("Emily", "Davis", "faculty.emily.davis@university.edu", "password123", "Professor", "Computer Science");
        
        employeeRepository.saveAll(Arrays.asList(faculty1, faculty2, faculty3, faculty4));
        System.out.println("Created 4 faculty members");
        
        // 2. Create Courses
        Course course1 = new Course("CS101", "Introduction to Programming", 1, "Fall", 3, 50);
        Course course2 = new Course("CS201", "Data Structures", 2, "Fall", 4, 40);
        Course course3 = new Course("CS301", "Database Systems", 3, "Spring", 4, 35);
        Course course4 = new Course("MATH101", "Calculus I", 1, "Fall", 4, 60);
        Course course5 = new Course("MATH201", "Linear Algebra", 2, "Spring", 3, 45);
        Course course6 = new Course("PHYS101", "Mechanics", 1, "Fall", 4, 50);
        Course course7 = new Course("CS401", "Software Engineering", 4, "Spring", 3, 30);
        Course course8 = new Course("CS302", "Operating Systems", 3, "Fall", 4, 40);
        
        courseRepository.saveAll(Arrays.asList(course1, course2, course3, course4, course5, course6, course7, course8));
        System.out.println("Created 8 courses");
        
        // 3. Create Faculty_Courses (Assign courses to faculty)
        FacultyCourse fc1 = new FacultyCourse(faculty1, course1);
        FacultyCourse fc2 = new FacultyCourse(faculty1, course2);
        FacultyCourse fc3 = new FacultyCourse(faculty1, course3);
        FacultyCourse fc4 = new FacultyCourse(faculty2, course4);
        FacultyCourse fc5 = new FacultyCourse(faculty2, course5);
        FacultyCourse fc6 = new FacultyCourse(faculty3, course6);
        FacultyCourse fc7 = new FacultyCourse(faculty4, course7);
        FacultyCourse fc8 = new FacultyCourse(faculty4, course8);
        FacultyCourse fc9 = new FacultyCourse(faculty1, course7); // Faculty1 also teaches CS401
        
        facultyCourseRepository.saveAll(Arrays.asList(fc1, fc2, fc3, fc4, fc5, fc6, fc7, fc8, fc9));
        System.out.println("Assigned courses to faculty");
        
        // 4. Create Course_Schedule
        CourseSchedule schedule1 = new CourseSchedule(course1, "Monday", "09:00-10:30", "Room 101");
        CourseSchedule schedule2 = new CourseSchedule(course1, "Wednesday", "09:00-10:30", "Room 101");
        CourseSchedule schedule3 = new CourseSchedule(course2, "Tuesday", "10:00-11:30", "Room 201");
        CourseSchedule schedule4 = new CourseSchedule(course2, "Thursday", "10:00-11:30", "Room 201");
        CourseSchedule schedule5 = new CourseSchedule(course3, "Monday", "14:00-15:30", "Room 301");
        CourseSchedule schedule6 = new CourseSchedule(course3, "Wednesday", "14:00-15:30", "Room 301");
        CourseSchedule schedule7 = new CourseSchedule(course4, "Tuesday", "08:00-09:30", "Room 102");
        CourseSchedule schedule8 = new CourseSchedule(course4, "Thursday", "08:00-09:30", "Room 102");
        CourseSchedule schedule9 = new CourseSchedule(course5, "Monday", "11:00-12:00", "Room 202");
        CourseSchedule schedule10 = new CourseSchedule(course5, "Wednesday", "11:00-12:00", "Room 202");
        CourseSchedule schedule11 = new CourseSchedule(course6, "Tuesday", "13:00-14:30", "Room 302");
        CourseSchedule schedule12 = new CourseSchedule(course6, "Thursday", "13:00-14:30", "Room 302");
        CourseSchedule schedule13 = new CourseSchedule(course7, "Friday", "10:00-12:00", "Room 401");
        CourseSchedule schedule14 = new CourseSchedule(course8, "Tuesday", "15:00-16:30", "Room 402");
        CourseSchedule schedule15 = new CourseSchedule(course8, "Thursday", "15:00-16:30", "Room 402");
        
        courseScheduleRepository.saveAll(Arrays.asList(schedule1, schedule2, schedule3, schedule4, schedule5, 
                schedule6, schedule7, schedule8, schedule9, schedule10, schedule11, schedule12, schedule13, schedule14, schedule15));
        System.out.println("Created course schedules");
        
        // 5. Create Specialisation
        Specialisation spec1 = new Specialisation("Computer Science", 120);
        Specialisation spec2 = new Specialisation("Mathematics", 110);
        Specialisation spec3 = new Specialisation("Physics", 115);
        Specialisation spec4 = new Specialisation("Software Engineering", 125);
        
        specialisationRepository.saveAll(Arrays.asList(spec1, spec2, spec3, spec4));
        System.out.println("Created 4 specialisations");
        
        // 6. Create Specialisation_Course
        SpecialisationCourse sc1 = new SpecialisationCourse(spec1, course1);
        SpecialisationCourse sc2 = new SpecialisationCourse(spec1, course2);
        SpecialisationCourse sc3 = new SpecialisationCourse(spec1, course3);
        SpecialisationCourse sc4 = new SpecialisationCourse(spec1, course8);
        SpecialisationCourse sc5 = new SpecialisationCourse(spec2, course4);
        SpecialisationCourse sc6 = new SpecialisationCourse(spec2, course5);
        SpecialisationCourse sc7 = new SpecialisationCourse(spec3, course6);
        SpecialisationCourse sc8 = new SpecialisationCourse(spec4, course7);
        SpecialisationCourse sc9 = new SpecialisationCourse(spec4, course3);
        SpecialisationCourse sc10 = new SpecialisationCourse(spec4, course8);
        
        specialisationCourseRepository.saveAll(Arrays.asList(sc1, sc2, sc3, sc4, sc5, sc6, sc7, sc8, sc9, sc10));
        System.out.println("Assigned courses to specialisations");
        
        // 7. Create Students
        Student student1 = new Student("Alice", "Williams", "S001", "alice.williams@student.edu");
        Student student2 = new Student("Bob", "Miller", "S002", "bob.miller@student.edu");
        Student student3 = new Student("Charlie", "Wilson", "S003", "charlie.wilson@student.edu");
        Student student4 = new Student("Diana", "Moore", "S004", "diana.moore@student.edu");
        Student student5 = new Student("Edward", "Taylor", "S005", "edward.taylor@student.edu");
        Student student6 = new Student("Fiona", "Anderson", "S006", "fiona.anderson@student.edu");
        Student student7 = new Student("George", "Thomas", "S007", "george.thomas@student.edu");
        Student student8 = new Student("Hannah", "Jackson", "S008", "hannah.jackson@student.edu");
        Student student9 = new Student("Ian", "White", "S009", "ian.white@student.edu");
        Student student10 = new Student("Julia", "Harris", "S010", "julia.harris@student.edu");
        Student student11 = new Student("Kevin", "Martin", "S011", "kevin.martin@student.edu");
        Student student12 = new Student("Laura", "Thompson", "S012", "laura.thompson@student.edu");
        Student student13 = new Student("Mark", "Garcia", "S013", "mark.garcia@student.edu");
        Student student14 = new Student("Nancy", "Martinez", "S014", "nancy.martinez@student.edu");
        Student student15 = new Student("Oliver", "Robinson", "S015", "oliver.robinson@student.edu");
        Student student16 = new Student("Patricia", "Clark", "S016", "patricia.clark@student.edu");
        Student student17 = new Student("Quinn", "Rodriguez", "S017", "quinn.rodriguez@student.edu");
        Student student18 = new Student("Rachel", "Lewis", "S018", "rachel.lewis@student.edu");
        Student student19 = new Student("Samuel", "Lee", "S019", "samuel.lee@student.edu");
        Student student20 = new Student("Tina", "Walker", "S020", "tina.walker@student.edu");
        Student student21 = new Student("Victor", "Hall", "S021", "victor.hall@student.edu");
        Student student22 = new Student("Wendy", "Allen", "S022", "wendy.allen@student.edu");
        Student student23 = new Student("Xavier", "Young", "S023", "xavier.young@student.edu");
        Student student24 = new Student("Yvonne", "King", "S024", "yvonne.king@student.edu");
        Student student25 = new Student("Zachary", "Wright", "S025", "zachary.wright@student.edu");
        
        studentRepository.saveAll(Arrays.asList(student1, student2, student3, student4, student5, 
                student6, student7, student8, student9, student10, student11, student12, student13, 
                student14, student15, student16, student17, student18, student19, student20, 
                student21, student22, student23, student24, student25));
        System.out.println("Created 25 students");
        
        // 8. Create Student_Courses (Enroll students in courses)
        // Year 1 students
        StudentCourse stc1 = new StudentCourse(student1, course1);
        StudentCourse stc2 = new StudentCourse(student1, course4);
        StudentCourse stc3 = new StudentCourse(student2, course1);
        StudentCourse stc4 = new StudentCourse(student2, course4);
        StudentCourse stc5 = new StudentCourse(student3, course1);
        StudentCourse stc6 = new StudentCourse(student3, course6);
        StudentCourse stc7 = new StudentCourse(student4, course1);
        StudentCourse stc8 = new StudentCourse(student4, course4);
        StudentCourse stc9 = new StudentCourse(student5, course4);
        StudentCourse stc10 = new StudentCourse(student5, course6);
        StudentCourse stc11 = new StudentCourse(student11, course1);
        StudentCourse stc12 = new StudentCourse(student11, course4);
        StudentCourse stc13 = new StudentCourse(student12, course1);
        StudentCourse stc14 = new StudentCourse(student12, course6);
        StudentCourse stc15 = new StudentCourse(student13, course4);
        StudentCourse stc16 = new StudentCourse(student13, course6);
        
        // Year 2 students
        StudentCourse stc17 = new StudentCourse(student6, course2);
        StudentCourse stc18 = new StudentCourse(student6, course5);
        StudentCourse stc19 = new StudentCourse(student7, course2);
        StudentCourse stc20 = new StudentCourse(student7, course5);
        StudentCourse stc21 = new StudentCourse(student8, course2);
        StudentCourse stc22 = new StudentCourse(student8, course5);
        StudentCourse stc23 = new StudentCourse(student14, course2);
        StudentCourse stc24 = new StudentCourse(student14, course5);
        StudentCourse stc25 = new StudentCourse(student15, course2);
        StudentCourse stc26 = new StudentCourse(student15, course6);
        StudentCourse stc27 = new StudentCourse(student16, course5);
        StudentCourse stc28 = new StudentCourse(student16, course6);
        
        // Year 3 students
        StudentCourse stc29 = new StudentCourse(student9, course3);
        StudentCourse stc30 = new StudentCourse(student9, course8);
        StudentCourse stc31 = new StudentCourse(student10, course3);
        StudentCourse stc32 = new StudentCourse(student10, course8);
        StudentCourse stc33 = new StudentCourse(student17, course3);
        StudentCourse stc34 = new StudentCourse(student17, course8);
        StudentCourse stc35 = new StudentCourse(student18, course3);
        StudentCourse stc36 = new StudentCourse(student18, course2);
        StudentCourse stc37 = new StudentCourse(student19, course3);
        StudentCourse stc38 = new StudentCourse(student19, course8);
        StudentCourse stc39 = new StudentCourse(student20, course3);
        StudentCourse stc40 = new StudentCourse(student20, course2);
        
        // Year 4 students
        StudentCourse stc41 = new StudentCourse(student21, course7);
        StudentCourse stc42 = new StudentCourse(student21, course8);
        StudentCourse stc43 = new StudentCourse(student22, course7);
        StudentCourse stc44 = new StudentCourse(student22, course3);
        StudentCourse stc45 = new StudentCourse(student23, course7);
        StudentCourse stc46 = new StudentCourse(student23, course8);
        StudentCourse stc47 = new StudentCourse(student24, course7);
        StudentCourse stc48 = new StudentCourse(student24, course3);
        StudentCourse stc49 = new StudentCourse(student25, course7);
        StudentCourse stc50 = new StudentCourse(student25, course8);
        
        // Additional enrollments for variety
        StudentCourse stc51 = new StudentCourse(student1, course2); // Year 1 taking Year 2 course
        StudentCourse stc52 = new StudentCourse(student6, course3); // Year 2 taking Year 3 course
        StudentCourse stc53 = new StudentCourse(student9, course7); // Year 3 taking Year 4 course
        StudentCourse stc54 = new StudentCourse(student2, course6); // Year 1 taking Physics
        StudentCourse stc55 = new StudentCourse(student7, course3); // Year 2 taking Year 3 course
        
        studentCourseRepository.saveAll(Arrays.asList(stc1, stc2, stc3, stc4, stc5, stc6, stc7, stc8, stc9, stc10,
                stc11, stc12, stc13, stc14, stc15, stc16, stc17, stc18, stc19, stc20, stc21, stc22, stc23, stc24,
                stc25, stc26, stc27, stc28, stc29, stc30, stc31, stc32, stc33, stc34, stc35, stc36, stc37, stc38,
                stc39, stc40, stc41, stc42, stc43, stc44, stc45, stc46, stc47, stc48, stc49, stc50, stc51, stc52,
                stc53, stc54, stc55));
        System.out.println("Enrolled students in courses");
        
        System.out.println("Initial data loaded successfully!");
        System.out.println("\nOAuth Login - Use Google account with email starting with 'faculty.':");
        System.out.println("faculty.john.smith@university.edu");
        System.out.println("faculty.sarah.johnson@university.edu");
        System.out.println("faculty.michael.brown@university.edu");
        System.out.println("faculty.emily.davis@university.edu");
        System.out.println("\nNote: Only emails starting with 'faculty.' are allowed to login.");
    }
    
    private void addAdditionalStudentsAndEnrollments() {
        // Get existing courses
        var courses = courseRepository.findAll();
        if (courses.isEmpty()) {
            System.out.println("No courses found. Please initialize base data first.");
            return;
        }
        
        Course course1 = courses.stream().filter(c -> "CS101".equals(c.getCode())).findFirst().orElse(null);
        Course course2 = courses.stream().filter(c -> "CS201".equals(c.getCode())).findFirst().orElse(null);
        Course course3 = courses.stream().filter(c -> "CS301".equals(c.getCode())).findFirst().orElse(null);
        Course course4 = courses.stream().filter(c -> "MATH101".equals(c.getCode())).findFirst().orElse(null);
        Course course5 = courses.stream().filter(c -> "MATH201".equals(c.getCode())).findFirst().orElse(null);
        Course course6 = courses.stream().filter(c -> "PHYS101".equals(c.getCode())).findFirst().orElse(null);
        Course course7 = courses.stream().filter(c -> "CS401".equals(c.getCode())).findFirst().orElse(null);
        Course course8 = courses.stream().filter(c -> "CS302".equals(c.getCode())).findFirst().orElse(null);
        
        if (course1 == null || course2 == null || course3 == null) {
            System.out.println("Required courses not found. Skipping additional data.");
            return;
        }
        
        // Count existing students to determine starting roll number
        long existingStudentCount = studentRepository.count();
        int startRollNumber = (int) existingStudentCount + 1;
        
        // Create additional students
        java.util.List<Student> newStudents = new java.util.ArrayList<>();
        for (int i = 0; i < 15; i++) {
            int rollNum = startRollNumber + i;
            String[] firstNames = {"Kevin", "Laura", "Mark", "Nancy", "Oliver", "Patricia", "Quinn", 
                                   "Rachel", "Samuel", "Tina", "Victor", "Wendy", "Xavier", "Yvonne", "Zachary"};
            String[] lastNames = {"Martin", "Thompson", "Garcia", "Martinez", "Robinson", "Clark", 
                                 "Rodriguez", "Lewis", "Lee", "Walker", "Hall", "Allen", "Young", "King", "Wright"};
            
            if (i < firstNames.length) {
                Student student = new Student(
                    firstNames[i],
                    lastNames[i],
                    "S" + String.format("%03d", rollNum),
                    firstNames[i].toLowerCase() + "." + lastNames[i].toLowerCase() + "@student.edu"
                );
                newStudents.add(student);
            }
        }
        
        if (!newStudents.isEmpty()) {
            studentRepository.saveAll(newStudents);
            System.out.println("Added " + newStudents.size() + " additional students");
            
            // Enroll new students in courses
            java.util.List<StudentCourse> newEnrollments = new java.util.ArrayList<>();
            for (int i = 0; i < newStudents.size(); i++) {
                Student student = newStudents.get(i);
                // Distribute enrollments across different courses
                if (i % 4 == 0 && course1 != null) {
                    newEnrollments.add(new StudentCourse(student, course1));
                }
                if (i % 4 == 1 && course2 != null) {
                    newEnrollments.add(new StudentCourse(student, course2));
                }
                if (i % 4 == 2 && course3 != null) {
                    newEnrollments.add(new StudentCourse(student, course3));
                }
                if (i % 4 == 3 && course4 != null) {
                    newEnrollments.add(new StudentCourse(student, course4));
                }
                // Add second course for some students
                if (i % 3 == 0 && course5 != null) {
                    newEnrollments.add(new StudentCourse(student, course5));
                }
                if (i % 5 == 0 && course6 != null) {
                    newEnrollments.add(new StudentCourse(student, course6));
                }
                if (i % 7 == 0 && course7 != null) {
                    newEnrollments.add(new StudentCourse(student, course7));
                }
                if (i % 8 == 0 && course8 != null) {
                    newEnrollments.add(new StudentCourse(student, course8));
                }
            }
            
            if (!newEnrollments.isEmpty()) {
                studentCourseRepository.saveAll(newEnrollments);
                System.out.println("Added " + newEnrollments.size() + " additional course enrollments");
            }
        }
    }
}

