package Latihan;

public class Manager extends Employee {

    // CONSTRUCTOR WAJIB DITAMBAHKAN
    public Manager(String name, int salary) {
        // Memanggil constructor dari kelas Employee
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        // Bonus untuk Manager adalah 100% dari gajinya
        return this.salary;
    }
}