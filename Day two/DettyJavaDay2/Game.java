import java.util.Scanner;
public class GGame{
public static void main(String[]args){

Scanner input=new Scanner(System.in);
System.out.print("Enter secret code : ");
int number=input.nextInt();
int secret=11;


      while(number != secret){

      if(number>secret){
      System.out.println("Guess is too high");
      }

      else if (number<secret){
      System.out.println("Guess is too low ");
      }

      else{
        System.out.print("invalid input");
      }
      System.out.print("Enter secret code : ");
      number=input.nextInt();
      
    }
    System.out.println("Congrats Guess is correct");
   }
 }
