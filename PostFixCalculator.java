import java.util.Scanner;

/**
 * Evaluates postfix expressions typed in by the user. Numbers are pushed
 * onto a stackand each operator pops two opratatyers, applies the
 * operation, and pushes the result .
 *
 * @author Sean Smith
 * @version December 11, 2026
 */
public class PostFixCalculator
{
    /**
     * Repeatedly reads a postfix expression and prints its value until
     * the user types DONE.
     *
     * @param args not used
     */
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a postfix expression or DONE to end: ");
        String expression = scanner.nextLine();

        while (!expression.equalsIgnoreCase("done")) {
               Stack<Double> stack = new Stack<Double>();
            Scanner token1 = new Scanner(expression);


          while (token1.hasNext()) {
              
              String tok = token1.next();

                if (tok.equals("+") || tok.equals("-")|| tok.equals("*") || tok.equals("/")) {
                    double op2 = stack.pop();
                    double op1 = stack.pop();
                    double result = 0.0;
                    if (tok.equals("+")) {
                        result = op1 + op2;
                    } 
                    else if (tok.equals("-")) 
                    {
                        result = op1 - op2;
                    } 
                    else if (tok.equals("*")) 
                    {
                        result = op1 * op2;
                    } 
                    else if (tok.equals("/")) 
                    {
                        result = op1 / op2;
                    }
                    stack.push(result);
                } 
                else 
                {
                    stack.push(Double.parseDouble(tok));
                }
            }

            double finalResultt = stack.pop();
            System.out.println("Result: " + finalResultt);
            System.out.println("Press enter to continue");
            scanner.nextLine();
            System.out.print("Enter a postfix expression or done to end: ");
            expression = scanner.nextLine();
        }
        scanner.close();
    }
}