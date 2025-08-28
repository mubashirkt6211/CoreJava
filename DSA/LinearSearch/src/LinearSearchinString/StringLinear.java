package LinearSearchinString;

public class StringLinear {

    public static void main(String[] args) {
        String str = "mubashir";
        char target = 'j';

        System.out.println(check(str, target));
    }

    static boolean check(String str, char target) {
        if (str.length() == 0) {
            return false;
        }

        for (int i = 0; i < str.length(); i++) {
            if (target == str.charAt(i)) {
                return true;
            }
        }
        return false;
    }
}
