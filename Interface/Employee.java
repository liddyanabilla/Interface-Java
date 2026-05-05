//package Interface;

public class Employee implements Payable {
    private Integer registrationNumber;
    private String name;
    private Integer salaryPerMonth;
    private Invoice[] invoices;

    public Employee(Integer registrationNumber, String name,
                    Integer salaryPerMonth, Invoice[] invoices) {
        this.registrationNumber = registrationNumber;
        this.name = name;
        this.salaryPerMonth = salaryPerMonth;
        this.invoices = invoices;
    }

    public Integer getRegistrationNumber() { return registrationNumber; }
    public String getName()                { return name; }
    public Integer getSalaryPerMonth()     { return salaryPerMonth; }
    public Invoice[] getInvoices()         { return invoices; }

    public double getTotalBelanja() {
        double total = 0;
        for (Invoice inv : invoices) {
            total += inv.getPayableAmount();
        }
        return total;
    }

    @Override
    public double getPayableAmount() {
        return salaryPerMonth - getTotalBelanja();
    }

    public void tampilkanInfo() {
        System.out.println("================================================");
        System.out.printf("No. Registrasi : %d%n", registrationNumber);
        System.out.printf("Nama Karyawan  : %s%n", name);
        System.out.printf("Gaji Pokok     : Rp%,d%n", salaryPerMonth);
        System.out.println("\nDetail Belanja Koperasi:");
        for (Invoice inv : invoices) {
            System.out.println(inv);
        }
        System.out.printf("%nTotal Belanja  : Rp%,.0f%n", getTotalBelanja());
        System.out.printf("Gaji Bersih    : Rp%,.0f%n", getPayableAmount());
        System.out.println("================================================");
    }
}