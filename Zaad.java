import java.util.Scanner;
public class Zaad {
    public static void main(String[] args) {


        System.out.println("WELCOME TO ZAAD PAYMENT SYSTEM");   
        int pin = 1234;
        int balance = 397 ;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your pin");
        int userPin = input.nextInt();
        if (userPin == pin) {
            {
                System.out.println("Welcome to Zaad Payment System");
                System.out.println("1. Itus hadhaaga");
                System.out.println("2. Lacag dirid");
                System.out.println("3. Lacag la bixid");
                System.out.println("4. ku iibso     ");
                System.out.println("5. itus dhaqdhaqaaqa");
                System.err.println("6. E-Voucher");
                System.out.println("7. kabax");

            }
            int option = input.nextInt();
            switch (option) {   

                case 1:
                    System.out.println("1.[ZAAD SERVERICES ]Xisaabtaada (123456789-4777777) Hadhaagedu waa " + " $"+ balance);
                    break;
                case 2:
                            System.out.println("2. fadlan gali lambarka qofka aad lacagta u direyso");
                                int number = input.nextInt();
                            System.out.println("Fadlan gali lacagta aad direyso");
                                int amount = input.nextInt();
                            if (amount > balance) {
                                System.out.println("Ma haysatid lacag kugu filan");
                            }
                            else {
                                balance -= amount;
                                System.out.println("Lacagta waa la diray. Hadhaagaagu waa " + " $" + balance);
                            }   

                    break;
                case 3:
                    System.out.println("3. fadlan gali aqoonsiga laanta");
                    int branchId = input.nextInt();
                    System.out.println("Fadlan gali lacagta aad la bixineyso");
                    int withdrawAmount = input.nextInt();
                    if (withdrawAmount > balance) {
                        System.out.println("Ma haysatid lacag kugu filan");
                    }
                    else {
                        balance -= withdrawAmount;
                        System.out.println("Lacagta waa la diray. Hadhaagaagu waa " + " $" + balance);
                    }
                    break;
                    case 4:
                    System.out.println("4. fadlan gali merchant number ");  
                    int merchantNumber = input.nextInt();
                    System.out.println("Fadlan gali lacagta aad ku iibsaneyso");
                    int purchaseAmount = input.nextInt();
                    if (purchaseAmount > balance) {
                        System.out.println("Ma haysatid lacag kugu filan");
                    }
                    else {
                        balance -= purchaseAmount;
                        System.out.println("Lacagta waa la diray. Hadhaagaagu waa " + " $" + balance);
                    }
                    break;
                    case 5:
                    System.out.println("1. dhaqdhaqaaqa oo kaliya  :");
                    System.err.println("2. warbixin kooban");
                    int subOption = input.nextInt();
                        

                    switch (subOption) {
                        case 1:
                            System.out.println("1. dhaqdhaqaaqa oo kaliya  :");
                            System.out.println("1. Lacag dirid: -$100");
                            break;
                    }
                            
                default:

                    System.out.println("Invalid option");      
                    
                }


                
        }
    }
}
       
        
    
    


    
