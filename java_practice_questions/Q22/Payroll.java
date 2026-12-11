interface Payroll {
    double calculateSalary();
    double calculateTax();
    double calculateNetSalary();
}
class PermanentEmployee implements Payroll {
    double basic;
    PermanentEmployee(double basic) { this.basic = basic; }
    public double calculateSalary() { return basic; }
    public double calculateTax() { return calculateSalary() * 0.10; }
    public double calculateNetSalary() { return calculateSalary() - calculateTax(); }
}
class ContractEmployee implements Payroll {
    double contractAmount;
    ContractEmployee(double amount) { contractAmount = amount; }
    public double calculateSalary() { return contractAmount; }
    public double calculateTax() { return calculateSalary() * 0.05; }
    public double calculateNetSalary() { return calculateSalary() - calculateTax(); }
}
class PartTimeEmployee implements Payroll {
    int hours;
    double rate;
    PartTimeEmployee(int hours, double rate) {
        this.hours = hours;
        this.rate = rate;
    }
    public double calculateSalary() { return hours * rate; }
    public double calculateTax() { return calculateSalary() * 0.02; }
    public double calculateNetSalary() { return calculateSalary() - calculateTax(); }
}
class PayrollDemo {
    static void showPayroll(Payroll p) {
        System.out.println("Gross Salary = " + p.calculateSalary());
        System.out.println("Tax = " + p.calculateTax());
        System.out.println("Net Salary = " + p.calculateNetSalary());
        System.out.println();
    }
    public static void main(String[] args) {
        Payroll p;
        System.out.println("Permanent Employee");
        p = new PermanentEmployee(50000);
        showPayroll(p);
        System.out.println("Contract Employee");
        p = new ContractEmployee(30000);
        showPayroll(p);
        System.out.println("Part-Time Employee");
        p = new PartTimeEmployee(80, 200);
        showPayroll(p);
    }
}
