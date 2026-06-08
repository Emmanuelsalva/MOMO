package vu.momo;
import java.util.*;
public class MOMO {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to MTN Mobile Money");
        System.out.println("============================================");
        System.out.println("Select the Best OPtion \n1: Second Money\n2:Airtime/Bundles\n3:Withdraw Money\n4:pay Bills\ndefault:Make Payment");
        int option = input.nextInt();
        
        switch(option){
            case 1:
                System.out.println("Send Money");
            case 2:
                System.out.println("Airtime/Bundles");
            case 3:
                System.out.println("Withdraw Money");
            case 4:
                System.out.println("Pay Bills"); 
            default:
                System.out.println("Make Payment");
        }
            
             
    }
}
