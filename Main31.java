import java.util.ArrayList;
class Employee {
    private int employeeId;
    private String employeeName;
    private String designation;
    public Employee(int employeeId, String employeeName, String designation) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.designation = designation;
    }
    public int getEmployeeId() {
        return employeeId;
    }
    public String getEmployeeName() {
        return employeeName;
    }
    public String getDesignation() {
        return designation;
    }
    public void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Designation: " + designation);
    }
}
class Project {
    private String projectName;
    private int duration;
    private String status;
    private ArrayList<Employee> employees;
    public Project(String projectName, int duration, String status) {
        this.projectName = projectName;
        this.duration = duration;
        this.status = status;
        employees = new ArrayList<>();
    }
    public String getProjectName() {
        return projectName;
    }
    public void addEmployee(Employee employee) {
        for (Employee e : employees) {
            if (e.getEmployeeId() == employee.getEmployeeId()) {
                System.out.println(employee.getEmployeeName()
                        + " is already allocated to this project.");
                return;
            }
        }
        employees.add(employee);

        System.out.println(employee.getEmployeeName()
                + " allocated successfully to " + projectName);
    }
    public void displayProject() {
        System.out.println("\nProject Name: " + projectName);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Status: " + status);

        System.out.println("\nAllocated Employees:");

        if (employees.isEmpty()) {
            System.out.println("No employees allocated.");
        } else {
            for (Employee e : employees) {
                System.out.println("ID: " + e.getEmployeeId()
                        + ", Name: " + e.getEmployeeName()
                        + ", Designation: " + e.getDesignation());
            }
        }

        System.out.println("Total Employees: " + employees.size());
    }
}
class Team {
    private String teamName;
    private ArrayList<Employee> teamMembers;
    public Team(String teamName) {
        this.teamName = teamName;
        teamMembers = new ArrayList<>();
    }
    public void addMember(Employee employee) {
        for (Employee e : teamMembers) {
            if (e.getEmployeeId() == employee.getEmployeeId()) {
                System.out.println("Employee already exists in team.");
                return;
            }
        }
        teamMembers.add(employee);
        System.out.println(employee.getEmployeeName()
                + " added to team " + teamName);
    }
    public void displayTeam() {
        System.out.println("\nTeam Name: " + teamName);
        System.out.println("Team Members:");

        for (Employee e : teamMembers) {
            System.out.println(e.getEmployeeId() + " - "
                    + e.getEmployeeName());
        }
    }
}
class ProjectManager extends Employee {
    private ArrayList<Project> managedProjects;

    public ProjectManager(int id, String name, String designation) {
        super(id, name, designation);
        managedProjects = new ArrayList<>();
    }
    public void assignProject(Project project) {
        managedProjects.add(project);
        System.out.println(getEmployeeName()
                + " is managing " + project.getProjectName());
    }
    public void displayReport() {
        System.out.println("\n========== PROJECT ALLOCATION REPORT ==========");

        displayEmployee();

        for (Project p : managedProjects) {
            p.displayProject();
        }

        System.out.println("===============================================");
    }
}
public class EmployeeProjectAllocation {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Arun", "Developer");
        Employee e2 = new Employee(102, "Priya", "Tester");
        Employee e3 = new Employee(103, "Rahul", "Designer");
        Team team = new Team("Development Team");
        team.addMember(e1);
        team.addMember(e2);
        team.addMember(e3);
        Project project = new Project(
                "Online Banking System", 6, "In Progress");
        project.addEmployee(e1);
        project.addEmployee(e2);
        project.addEmployee(e3);
        project.addEmployee(e1);
        ProjectManager manager = new ProjectManager(
                201, "Suresh", "Project Manager");
        manager.assignProject(project);
        team.displayTeam();
        manager.displayReport();
    }
}
