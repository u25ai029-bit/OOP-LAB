class NumberPyramid {
    public static void main(String[] args) {

        int rows = 5;

        for (int i = 0; i < rows; i++) {

            // Print spaces
            for (int s = rows - i; s > 1; s--) {
                System.out.print("    ");
            }

            // Left side (increasing)
            int num = 1;
            for (int j = 0; j <= i; j++) {
                System.out.print(num + "   ");
                num = num * 2;
            }

            // Right side (decreasing)
            num = num / 4;
            for (int j = 0; j < i; j++) {
                System.out.print(num + "   ");
                num = num / 2;
            }

            System.out.println();
        }
    }
}
