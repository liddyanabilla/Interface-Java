//package Interface;

public class Main {
    public static void main(String[] args) {

        // Data belanja karyawan 1
        Invoice[] belanjaAndi = {
            new Invoice("Beras 5kg",       2, 65000),
            new Invoice("Minyak Goreng",   3, 20000),
            new Invoice("Sabun Mandi",     5,  8000)
        };

        // Data belanja karyawan 2
        Invoice[] belanjaSiti = {
            new Invoice("Gula Pasir",      4, 15000),
            new Invoice("Kopi Sachet",    10,  5000)
        };

        // Data belanja karyawan 3
        Invoice[] belanjaRudi = {
            new Invoice("Deterjen",        2, 35000),
            new Invoice("Shampoo",         3, 25000),
            new Invoice("Teh Kotak",      12,  4500)
        };

        Employee[] karyawan = {
            new Employee(1001, "Andi Pratama",  5000000, belanjaAndi),
            new Employee(1002, "Siti Rahayu",   4500000, belanjaSiti),
            new Employee(1003, "Rudi Santoso",  6000000, belanjaRudi)
        };

        System.out.println("=== LAPORAN PENGGAJIAN KOPERASI NV. MENEER ===\n");

        // Tampilkan info tiap karyawan secara polimorfis
        for (Employee emp : karyawan) {
            emp.tampilkanInfo();
            System.out.println();
        }

        // Rekap via interface Payable (polimorfisme)
        System.out.println("=== REKAP GAJI BERSIH (POLIMORFIS via Payable) ===");
        Payable[] payables = karyawan;
        for (int i = 0; i < payables.length; i++) {
            System.out.printf("Karyawan %d - Gaji Bersih: Rp%,.0f%n",
                i + 1, payables[i].getPayableAmount());
        }
    }
}