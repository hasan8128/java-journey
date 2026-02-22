import java.util.Scanner;

public class scan{
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);


        System.out.println("Enter your name: ");
        String name  = scanner.nextLine();
        System.out.println("Hello "+ name);

        System.out.println("what is your age: ");
        int age = scanner.nextInt();
        System.out.println(name + " is " + age + " years old.");

        
        
        scanner.close();

    }
}