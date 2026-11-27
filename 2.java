public class BankAccount {
    private final String accountNumber;
    public BankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public void changeAccountNumber(String newNumber) {
        // невозможно потому что final дает задать accountNumber только один раз
    }
}

class Parent {
    public final void displayMessage(){
        IO.println("This is a final method");
    }
}
class Child extends Parent{
    // public void displayMessage() {
        // ошибка т к final запрещает классам наследникам менять его реализацию
    // }
}
