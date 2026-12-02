class FundTransfer {

    double balance = 200000;

    // 1. Net Banking
    void transferFund(long accNo, double amount) {

        double fee = 0;

        if (amount > 0 && amount + fee <= balance) {
            balance = balance - (amount + fee);

            System.out.println("Net Banking Transfer");
            System.out.println("Account No: " + accNo);
            System.out.println("Amount: " + amount);
            System.out.println("Transaction Fee: " + fee);
            System.out.println("Transfer Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // 2. UPI Transfer
    void transferFund(String upiId, double amount) {

        if (amount > 100000) {
            System.out.println("UPI Limit Exceeded");
        }
        else if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("UPI Transfer Successful");
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    // 3. IMPS / NEFT Transfer
    void transferFund(long accNo, double amount,
                      boolean isImmediate) {

        if (isImmediate) {
            double fee = 5 + (amount * 18 / 100);

            if (amount > 0 && amount + fee <= balance) {
                balance -= (amount + fee);
                System.out.println("IMPS Transfer Successful");
                System.out.println("Additional Fee: " + fee);
            } else {
                System.out.println("Insufficient Balance");
            }
        }
        else {
            standardNEFT(accNo, amount);
        }
    }

    // Standard NEFT
    void standardNEFT(long accNo, double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("NEFT Transfer Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // 4. Mobile Wallet
    void transferFund(String mobileNo, int amount) {

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Mobile Wallet Transfer Successful");
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    public static void main(String[] args) {

        FundTransfer obj = new FundTransfer();

        obj.transferFund(123456789L, 5000.0);
        obj.transferFund("loke@upi", 2000.0);
        obj.transferFund(987654321L, 3000.0, true);
        obj.transferFund("9876543210", 1000);
    }
}