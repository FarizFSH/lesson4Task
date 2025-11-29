//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int correctPin = 1234;
        int attempts = 3;
        double balance = 500;

        // PIN yoxlanışı
        for (int i = 1; i <= attempts; i++) {
            System.out.print("PİN kodunu daxil edin: ");
            int pin = sc.nextInt();

            if (pin == correctPin) {
                System.out.println("Sistemə daxil oldunuz!");

                // Menu sistemi
                while (true) {
                    System.out.println("=== ATM MENYU ===");
                    System.out.println("1. Balansı göstər");
                    System.out.println("2. Pul çıxar");
                    System.out.println("3. Pul yatır");
                    System.out.println("4. Çıxış");
                    System.out.print("Seçiminizi edin: ");

                    int choice = sc.nextInt();

                    switch (choice) {
                        case 1:
                            System.out.println("Cari balans: " + balance + " AZN");
                            break;

                        case 2:
                            System.out.print("Çıxarmaq istədiyiniz məbləğ: ");
                            double withdraw = sc.nextDouble();

                            if (withdraw <= 0) {
                                System.out.println("Məbləğ 0 və ya mənfi ola bilməz!");
                            } else if (withdraw > balance) {
                                System.out.println("Kifayət qədər balansınız yoxdur!");
                            } else {
                                balance -= withdraw;
                                System.out.println("Əməliyyat uğurludur!");
                                System.out.println("Qalıq balans: " + balance + " AZN");
                            }
                            break;

                        case 3:
                            System.out.print("Yatırmaq istədiyiniz məbləğ: ");
                            double deposit = sc.nextDouble();

                            if (deposit <= 0) {
                                System.out.println("Yatırılan məbləğ 0 və ya mənfi ola bilməz!");
                            } else {
                                balance += deposit;
                                System.out.println("Əməliyyat uğurludur!");
                                System.out.println("Yeni balans: " + balance + " AZN");
                            }
                            break;

                        case 4:
                            System.out.println("Sistemdən çıxış edildi. Təşəkkürlər!");
                            return; // proqramı tam dayandırır

                        default:
                            System.out.println("Yanlış seçim! Menyudan birini seçin.");
                    }
                }
            }
            else {
                if (i == attempts) {
                    System.out.println("Kartınız bloklandı!");
                } else {
                    System.out.println("Yanlış PİN. Yenidən cəhd edin.");
                }
            }
        }

    }
}