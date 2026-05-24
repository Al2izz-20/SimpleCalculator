import java.util.Scanner;
    public class SimpleCalculator {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            
            double no1, no2, ansure;
            char operator;
            
            System.out.println("Enter fisrt number: ");
            no1 = input.nextDouble();
            
            System.out.println("Enter operator (+, -, *, /):");
            operator = input.next().charAt(0);
            
            System.out.println("Enter second number: ");
            no2 = input.nextDouble();
            
            switch(operator){
                case '+':
                   ansure = no1 + no2;
                    System.out.println("ansure: " + ansure);
                    break;
                    
                case '-':
                    ansure = no1 - no2;
                    System.out.println("ansure: " + ansure);
                    break;
                    
                case '*':
                   ansure = no1 * no2;
                    System.out.println("ansure: " + ansure);
                    break;
                
                case '/':
                    if(no2 == 0){
                        System.out.println("Can't divide by zero");
                    } else{
                        ansure = no1 / no2;
                        System.out.println("ansure: " + ansure);
                    }
                    break;
                    
                    default:
                        System.out.println("Invalid operator");
            }
            
        }
    }