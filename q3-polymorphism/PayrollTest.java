// Name: Antwi Silas
// Student ID: 22450666
// Question 3


public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Kwame Mensah", "S001", 3000),
                new HourlyEmployee("Ama Boateng", "H002", 20, 180),
                new CommissionEmployee("Kofi Asante", "C003", 2000, 10000, 0.05),
                new Intern("Esi Owusu", "I004"),
                new HourlyEmployee("Yaw Darko", "H005", 20, 120)
        };

        // Print each employee
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        // Both versions of the bonus
        Employee seller = staff[2];
        System.out.printf("Bonus at 10%%: GHS %.2f%n", Payroll.calculateBonus(seller));
        System.out.printf("Bonus at 15%%: GHS %.2f%n", Payroll.calculateBonus(seller, 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        // Getters
        System.out.println("Name: " + seller.getName());
        System.out.println("Staff ID: " + seller.getStaffId());
    }
}