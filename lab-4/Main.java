interface Function {
    int evaluate(int x);
}

class Half implements Function {
    public int evaluate(int x) {
        return x / 2;
    }
}

class Main {
    static int[] halfArray(int[] arr) {
        Function f = new Half();
        int[] result = new int[arr.length];

        for (int i = 0; i < arr.length; i++)
            result[i] = f.evaluate(arr[i]);

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30};
        int[] res = halfArray(arr);

        for (int i : res)
            System.out.print(i + " ");
    }
}
