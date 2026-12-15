
import java.util.*;

public class Main {
    public static void main(String[] args) {

        String s = ")()())";

        ArrayList<Integer> st = new ArrayList<>();

        st.add(-1);

        int max = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                st.add(i);
            } 
            else {
                st.remove(st.size() - 1);

                if (st.isEmpty()) {
                    st.add(i);
                } 
                else {
                    int len = i - st.get(st.size() - 1);

                    if (len > max) {
                        max = len;
                    }
                }
            }
        }

        System.out.println(max);
    }
}
