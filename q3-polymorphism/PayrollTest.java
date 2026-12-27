// Name: George Gbagba | Student ID: 22487993 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "STF-001", 5000),
            new HourlyEmployee("Kwame Ofori", "STF-002", 30, 170),
            new CommissionEmployee("Esi Addo", "STF-003", 2500, 40000, 0.05),
            new Intern("Yaw Boateng", "STF-004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for first employee: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for first employee: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
