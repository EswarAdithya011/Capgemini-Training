package Day_8;

public class BankDetails {
    private long accountNumber;
    private String accountHolderName;
    private int IFSC;
    private float accountBalance;
    private int MICR;

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public void setIFSC(int IFSC) {
        this.IFSC = IFSC;
    }

    public void setAccountBalance(float accountBalance) {
        this.accountBalance = accountBalance;
    }

    public void setMICR(int MICR) {
        this.MICR = MICR;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public int getIFSC() {
        return IFSC;
    }

    public float getAccountBalance() {
        return accountBalance;
    }

    public int getMICR() {
        return MICR;
    }

    public void getDisplay() {
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Account Holder Name: " + getAccountHolderName());
        System.out.println("IFSC: " + getIFSC());
        System.out.println("Balance: " + getAccountBalance());
        System.out.println("MICR: " + getMICR());
    }
}
