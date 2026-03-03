package Day_8;

import java.util.Scanner;

public class Bank {
    public static void main(String[] args) {
        BankDetails bd = new BankDetails();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        bd.setAccountNumber(sc.nextLong());
        System.out.print("Enter Account Holder Name: ");
        bd.setAccountHolderName(sc.next());
        System.out.print("Enter IFSC Code: ");
        bd.setIFSC(sc.nextInt());
        System.out.print("Enter Account Balance: ");
        bd.setAccountBalance(sc.nextFloat());
        System.out.print("Enter MICR Code: ");
        bd.setMICR(sc.nextInt());

        bd.getDisplay();

        sc.close();
    }
}
