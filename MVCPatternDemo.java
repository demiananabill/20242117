public class MVCPatternDemo {
    public static void main(String[] args) {
        Employee model = new Employee(101, "Ahmed Ali", "ahmed@example.com");
        EmployeeView view = new EmployeeView();
        EmployeeController controller = new EmployeeController(model, view);

        controller.view();
        controller.setEmployeeName("Mohamed Hassan");
        controller.view();
    }
}