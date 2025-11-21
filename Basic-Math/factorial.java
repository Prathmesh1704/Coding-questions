import java.util.Scanner;
class factorial { 
    static int facto(int num){
        int i = 1;
        int fact =1;
        if(num==1||num ==0){
            return 1;
        }
        else {
            for(i=1;i<=num;i++){
                 fact = fact*i;
            }
        return fact;
        }
        
    }

    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number :");
        int num = sc.nextInt();
        int fact = facto(num);
        System.out.println("factorial of num is:" + fact);
    }
}