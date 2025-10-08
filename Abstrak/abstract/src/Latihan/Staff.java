package Latihan;

public class Staff extends Employee {
    private int jamKerja;
    private double upahPerJam;

    public Staff(String name, int salary, int jamKerja, double upahPerJam) {
        super(name, salary);
        this.jamKerja = jamKerja;
        this.upahPerJam = upahPerJam;
    }

    @Override
    public double calculateBonus() {
        return this.jamKerja * this.upahPerJam;
    }
}