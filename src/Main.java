public class Main {
    public static void main(String[] args) {
        University university = new University();
        UniversityService service = new UniversityService(university);

        Faculty faculty = service.createFaculty("Computer Science");

        System.out.println("Created faculty: " + faculty.getName());
        System.out.println("Total faculties: " + university.getFacultyCount());

        Institute institute = service.createInstitute(faculty, "Software Engineering", "Building A");

        System.out.println("Created institute: " + institute.getName());
        System.out.println("Institutes in faculty: " + faculty.getInstituteCount());

        Employee employee = service.registerEmployee(1, "Ivan Petrov");

        service.assignEmployeeToInstitute(employee, institute);

        System.out.println("Registered employee: " + employee.getFullName());
        System.out.println("Total employees: " + service.getRegisteredEmployeeCount());
        System.out.println("Employees in institute: " + institute.getEmployeeCount());

        // Create lecturer and course
        Lecturer lecturer = service.registerLecturer(2, "Anna Smirnova");

        Course course = service.createCourse("Software Architecture");
        service.assignLecturerToCourse(lecturer, course);

        System.out.println("Created course: " + course.getTitle());
        System.out.println("Assigned lecturer: " +
                course.getLecturer().getFullName());


        ResearchAssociate researcher = service.registerResearchAssociate(3, "Pavel Sidorov");

        Project project = service.createProject("Requirements Automation");
        service.assignResearchAssociateToProject(researcher, project, 24);

        System.out.println("Created project: " + project.getTitle());
        System.out.println("Project participants: " + project.getParticipantCount());

        System.out.println("Total registered employees: " + service.getRegisteredEmployeeCount());

        System.out.println("Lecturer is ResearchAssociate: " + (lecturer instanceof ResearchAssociate));

        System.out.println("Lecturer is Employee: " + (lecturer instanceof Employee));

        System.out.println("\n--- UNIVERSITY STATISTICS ---");
        System.out.println("Total courses: " + service.getCourseCount());
        System.out.println("Total projects: " + service.getProjectCount());

        System.out.println("\n--- LECTURER COURSES ---");
        lecturer.viewAssignedCourses();

        System.out.println("\n--- RESEARCH PROJECTS ---");
        researcher.viewParticipatingProjects();
    }
}