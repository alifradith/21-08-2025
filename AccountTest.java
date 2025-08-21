public class AccountTest {
public static void main(String[] args){
savingaccont sa0001 = new savingaccont();
sa0001.name = "raihan arkan";
sa0001.balance = 1000;
sa0001.interestRate = 0.02;
savingaccont sa0002 = new savingaccont();
sa0002.name = "reza al fath ";
sa0002.balance = 2000;   
sa0002.interestRate = 0.03;
System.out.println("Account Name: " + sa0002.name);
sa0002.displayCustomer();
System.out.println("Account Name: " + sa0001.name);
sa0001.displayCustomer();

}//end class AccountTest
} //end main method