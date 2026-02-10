import java.util.Scanner;

class PerfectString {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s = sc.nextLine();

        int[] freq = new int[256];
        boolean perfect = true;

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
            if (freq[s.charAt(i)] > 1) {
                perfect = false;
                break;
            }
        }

        if (perfect)
            System.out.println("Perfect String");
        else
            System.out.println("Not a Perfect String");
    }
}