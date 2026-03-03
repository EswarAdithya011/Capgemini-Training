package Day_6;

import java.util.Scanner;

public class Bikes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Bike Specifications Menu =====");
        System.out.println("1. Yamaha R15");
        System.out.println("2. KTM Duke 390");
        System.out.println("3. Royal Enfield Classic 350");
        System.out.println("4. TVS Apache RTR 160");
        System.out.print("Enter your choice (1-4): ");

        int choice = sc.nextInt();

        switch (choice) {
        case 1:
            showYamahaR15Specs();
            break;
        case 2:
            showKtmDuke390Specs();
            break;
        case 3:
            showReClassic350Specs();
            break;
        case 4:
            showTvsApache160Specs();
            break;
        default:
            System.out.println("Invalid choice. Please select 1-4 only.");
        }

        sc.close();
    }

    public static void showYamahaR15Specs() {
        System.out.println("\n--- Yamaha R15 ---");
        System.out.println("Engine      : 155 cc, liquid-cooled, single-cylinder");
        System.out.println("Power       : ~18.4 PS @ 10000 rpm");
        System.out.println("Torque      : ~14.2 Nm @ 7500 rpm");
        System.out.println("Transmission: 6-speed");
        System.out.println("ABS         : Dual-channel");
    }

    public static void showKtmDuke390Specs() {
        System.out.println("\n--- KTM Duke 390 ---");
        System.out.println("Engine      : 373 cc, liquid-cooled, single-cylinder");
        System.out.println("Power       : ~43.5 PS");
        System.out.println("Torque      : ~37 Nm");
        System.out.println("Transmission: 6-speed with slipper clutch");
        System.out.println("Features    : TFT display, ride-by-wire, ABS");
    }

    public static void showReClassic350Specs() {
        System.out.println("\n--- Royal Enfield Classic 350 ---");
        System.out.println("Engine      : 349 cc, air-oil cooled, single-cylinder");
        System.out.println("Power       : ~20.2 PS");
        System.out.println("Torque      : ~27 Nm");
        System.out.println("Transmission: 5-speed");
        System.out.println("Type        : Classic cruiser");
    }

    public static void showTvsApache160Specs() {
        System.out.println("\n--- TVS Apache RTR 160 ---");
        System.out.println("Engine      : 159.7 cc, air-cooled, single-cylinder");
        System.out.println("Power       : ~16 PS");
        System.out.println("Torque      : ~13.9 Nm");
        System.out.println("Transmission: 5-speed");
        System.out.println("Brakes      : Disc (front), drum/disc (rear) with ABS (varies by model)");
    }
}