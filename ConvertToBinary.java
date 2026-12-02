import java.util.Scanner;
/**
 * Write a description of class ConvertToBinary here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ConvertToBinary
{
    public static void main(String[] args){
        Scanner scnr = new Scanner(System.in);
        Stack<Integer> stack = new Stack<Integer>();

        System.out.print("Enter an integer in (0, " + Integer.MAX_VALUE + ") or done to end: ");
        String input = scnr.nextLine().trim();
        while(!input.equalsIgnoreCase("done")) {
            try{
                int num = Integer.parseInt(input);
                if(num < 0){
                    System.out.println("Enter an integer that is not negative"); 
                }else{
                    if(num== 0){
                        stack.push(0);
                    }else{
                        while(num > 0){
                            stack.push(num % 2);
                            num /= 2;
                        }
                    }
                    System.out.print("The eqquivalent binary number is: ");
                    while(!stack.isEmpty()){
                        System.out.print(stack.pop());
                    }
                    System.out.println();
                    
                    System.out.println("Hit Enter to Keep Going");
                    scnr.nextLine();
                    System.out.print('\f');
                }
                

            }catch(NumberFormatException e){
            System.out.print("Not valid inter a valid integer");
            }
            System.out.print("Enter an integer in [0, " + Integer.MAX_VALUE + "] or done to end: ");
            input = scnr.nextLine().trim();
        }

    }
}