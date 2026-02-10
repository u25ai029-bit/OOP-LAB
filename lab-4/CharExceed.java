
import java.util.Scanner;

class CharExceed {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s = sc.nextLine();

        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int[] count = new int[256];

        for (int i = 0; i < s.length(); i++)
            count[s.charAt(i)]++;

        System.out.println("Characters exceeding count:");
        for (int i = 0; i < 256; i++)
            if (count[i] > n)
                System.out.print((char) i + " ");
    }
}