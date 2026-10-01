// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args){
        System.out.println(Exercises.isEven(5));
        System.out.println(Exercises.max3(1,2,3));
        System.out.println(Exercises.dayType(6));
        System.out.println(Exercises.sumTo(4));
        System.out.println("Number of digits " + Exercises.countDigits(12));
        int[] list=new int[3];
        list[0]=1;
        list[1]=2;
        list[2]=3;
        System.out.println("Max: " + Exercises.max(list));
        System.out.println(Exercises.isPalindrome("level"));
    }
}
        // Task 1 (warm up). true when n is even.
