import java.util.Scanner;

class PasswordCheck {

    static boolean isValid(String s) {

        if (s.length() < 5 || s.length() > 12)
            return false;

        boolean lower = false, digit = false;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isUpperCase(ch) || !Character.isLetterOrDigit(ch))
                return false;

            if (Character.isLowerCase(ch))
                lower = true;

            if (Character.isDigit(ch))
                digit = true;

            if (i > 0 && ch == s.charAt(i - 1))
                return false;
        }
        return lower && digit;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        if (isValid(pass))
            System.out.println("Password is valid");
        else
            System.out.println("Password is invalid");
    }
}