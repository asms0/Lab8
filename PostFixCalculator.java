import java.util.Scanner;

/**
 * Write a description of class PostFixCalculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PostFixCalculator
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a postfix expression or DONE to end: ");
        String expression = scanner.nextLine().trim();
        while(!expression.equalsIgnoreCase("done")){
            Stack<Double> stack = new Stack<Double>();
            String[] tokens = expression.split("\\s+");
            
            for(String token : tokens){
                double operand2 = stack.pop();
                double operand1 = stack.pop();
                double result = 0.0;
                if(token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")){
                    if (token.equals("+")){
                        result = operand1 + operand2;
                    } else if (token.equals("-")){
                        result = operand1 - operand2;
                    } else if(token.equals("*")){
                        result = operand1 * operand2;
                    } else if (token.equals("/")){
                        result = operand1 / operand2;
                    }
                    stack.push(result);
                } else {
                    stack.push(Double.parseDouble(token));
                }
            }
            double finalResult = stack.pop();
            System.out.println("Press enter to continue");
            scanner.nextLine();
            System.out.print("Enter a postfix expression or DONE to end: ");
            expression = scanner.nextLine().trim();
        }
        scanner.close();
    }
}