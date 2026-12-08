import java.util.Arrays;

public class new_class {
    public static void main(String[] args) {
        int[] n = new int[15];
        int count = 100;
        for (int i = 0; n.length > i; i++) {
            n[i] = count;
            count--;
        }

        System.out.println(Arrays.toString(n));
    }
}
