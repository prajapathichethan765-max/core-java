class BankAccountRunner {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();
        System.out.println(BankAccount.bankName);
        System.out.println(BankAccount.branch);
        System.out.println(b1.accountHolder);
        System.out.println(b1.accountType);
        System.out.println(b1.accountGrade);
        System.out.println(b1.accountNumber);
        System.out.println(b1.isActive);
        System.out.println(b1.age);
        System.out.println(b1.interestRate);
        System.out.println(b1.balance);

        BankAccount b2 = new BankAccount();
        BankAccount b3 = new BankAccount();
        BankAccount b4 = new BankAccount();
        BankAccount b5 = new BankAccount();
    }
}