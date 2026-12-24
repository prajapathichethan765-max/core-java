class BankAccount {
    static String bankName = "SBI";
    static String branch = "YELAHANKA";

    String accountHolder;
    byte accountType;
    char accountGrade;
    long accountNumber;
    boolean isActive;
    short age;
    float interestRate;
    double balance;

    BankAccount() {
        System.out.println("BankAccount constructor");
    }
}

