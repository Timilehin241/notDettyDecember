public class FibonacciNumbers{
public static void main(String[] args){
int number1 = 1;
int number2 = 1;

while(number1 <= 100){
int total = number1 + number2;
System.out.print(number1 + " ");

number1 = number2;
number2 = total;

}
}
}

