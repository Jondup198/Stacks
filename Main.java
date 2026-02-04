import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        char[] chars;

        Scanner sc = new Scanner(System.in);
        String word = sc.nextLine();
        String reverse="";
        chars = new char[word.length()];
        Stack stack = new Stack(word.length(), chars, -1);

        for(int i=0; i<word.length(); i++){
            stack.push(word.charAt(i));
        }
        char c=stack.peek();
        System.out.println(c);
        for(int i= stack.pointer; i> -1; i--) {
            reverse = reverse + stack.pop(chars[i]);

        }
        System.out.print(reverse);


    }
}