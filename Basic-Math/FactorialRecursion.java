
import java.util.Scanner;
public class FactorialRecursion {
    
    int Facto(int num){
        int i = 1;
        if(num==0||num==1){
            return 1;
        }
        else{
            return num*Facto(num-1);
        }
    }

    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter number:");
        int  num =  sc.nextInt();
        FactorialRecursion obj = new FactorialRecursion();
        int Fact =obj.Facto(num);
        System.out.println("Factorial of number is:" + Fact);

        }
    }


