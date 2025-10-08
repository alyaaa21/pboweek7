package Latihan;

public class App {
    public static void main(String[] args) {
        Manager manajer = new Manager("Budi", 10000000);
        Staff staff = new Staff("Ani", 4000000, 160, 50000);
        System.out.println("Nama: " + manajer.name); 
        System.out.println("Bonus yang Dihitung: Rp " + manajer.calculateBonus());
        System.out.println(); 
        System.out.println("Nama: " + staff.name);
        System.out.println("Bonus yang Dihitung: Rp " + staff.calculateBonus());
    }
}