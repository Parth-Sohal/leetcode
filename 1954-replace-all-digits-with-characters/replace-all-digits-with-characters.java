class Solution {
    public String replaceDigits(String s) {

        StringBuilder sb = new StringBuilder();
        int n = s.length();

        for(int i = 1 ; i < n ; i+=2){
            char ch = (char)(s.charAt(i-1) + (s.charAt(i) - '0'));
            sb.append(s.charAt(i-1));
            sb.append(ch);
        }


        if (n % 2 == 1) {
            sb.append(s.charAt(n - 1));
        }

        return sb.toString() ;
        
    }
}