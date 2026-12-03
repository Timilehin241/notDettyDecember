import java.util.Scanner;
public class Relationship {
public static boolean printNumber(int firstPetals, int secondPetals){
boolean relationshipCheck = false;
if(firstPetals % 2 == 0 && secondPetals % 2 == 0 || firstPetals % 2 != 0 && secondPetals % 2 != 0){
relationshipCheck = true;        
}
return relationshipCheck;
}
public static void main(String[] args){
Scanner input = new Scanner(System.in);
System.out.print("Enter number of petals on Sarah's flower: ");
int flowerNumberOne = input.nextInt();
System.out.print("Enter number of petals on Timmy's flower: ");
int flowerNumberTwo = input.nextInt();

if(printNumber(flowerNumberOne, flowerNumberTwo)){
System.out.println("Yes!!!, they are in love.");
}else{
System.out.println("Ooh sorry, they are not in love!!!");
}
        
}
}
