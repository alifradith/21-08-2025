public class savingaccont {
    public String name;
    public double balance;
    public double interestRate = 0.02;

    

    public void displayCustomer() {
        System.out.println("Customer: " + name);
        System.out.println("saldo: " + balance);
        System.out.println("tarif bunga: " + interestRate);
    }
}