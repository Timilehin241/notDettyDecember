public class WordCount{
public static void main(String[] args){
String sentence  = "My favourite food is rice";
String[] words = sentence.split(" ");
int count = 0;
for (String word : words) {
if (word.length() > 5) {
count++;
}
}
System.out.println("The Words longer than 5 letters in a sentence: " + count);
}
}
