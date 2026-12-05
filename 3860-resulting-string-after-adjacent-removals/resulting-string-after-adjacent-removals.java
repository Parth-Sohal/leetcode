class Solution {
    public String resultingString(String s) {

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            int ch = s.charAt(i) - 'a';

            if (st.isEmpty()) {
                st.push(ch);
            }

            else {

                int a = (ch - 1 + 26) % 26;
                int b = (ch + 1) % 26;

                if (st.peek() == a || st.peek() == b) {
                    st.pop();
                }

                else {
                    st.push(ch);
                }

            }

        }

        StringBuilder sb = new StringBuilder();

        while (!st.isEmpty()) {
            sb.append((char) (st.pop() + 'a'));
        }

        return sb.reverse().toString();

    }
}