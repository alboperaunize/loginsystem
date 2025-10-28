
package albopera;
import java.util.Scanner;
public class Albopera {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        boolean r = true;

        String [][] account = new String [10][2];
        int count = 0;
        String user;
        String pass;
        
        while (r){
        
        
        System.out.println("===LOGIN SYSTEM===");
        System.out.println("[1]Login");
        int login = 1;
        System.out.println("[2]Register");
        int register = 2;
        System.out.println("[3]Exit");
        int exit = 3;
            System.out.println("");
        
        int choose = sc.nextInt();sc.nextLine();
        
            if (choose==login){
                System.out.println("Enter Username: ");
                user = sc.nextLine();
                System.out.println("Enter Password: ");
                pass = sc.nextLine();
                
                boolean C = false;
                
                for (int i = 0; i<count; i++){
                    if (account [i][0].equals(user) && account [i][1].equals(pass)){
                        C = true;
                        break;
                            

                    }}
                    
                    if (C){
                        System.out.println("Hello "+user+"!");
                    }else {
                        System.out.println("Invalid Username or Password!");
                    }
                }
                
             
            
            if (choose==register){
                System.out.println("Enter Username: ");
                user = sc.nextLine();
                    
                
                boolean Y = false;
                    for (int i = 0; i<count; i++){
                        if (account [i][0].equals(user)){
                            Y = true;
                            break;
                        }}
                        
                        if (Y){
                            System.out.println("Username already exist!");
                        } else {
                        
                    
                
                System.out.println("Enter Password: ");
                pass = sc.nextLine();
                System.out.println("Confirm Password: ");
                String confi = sc.nextLine();
                
                if (confi.equals(pass)){
                    System.out.println("Successfully Registered!");
                    
                    account [count][0] = user;
                    account [count][1] = pass;
                    count++;
                    
                }else {System.out.println("Password and Confirm Password did not match!!");}
                
                        }
                    }
            
                System.out.println("");
        
            if (choose==exit){r = false;System.out.println("Goodbye!");r=false;}
        }

                }
      }
    
    

