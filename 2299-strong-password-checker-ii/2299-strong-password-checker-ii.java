class Solution {
    public boolean strongPasswordCheckerII(String password) {
        int l = password.length();
        if( l < 8 ) return false;

        boolean isLow = false;
        boolean isUp = false;
        boolean isNum = false;
        boolean isSpe = false;
        

        for(int i = 0;i<l;i++){
            char ch = password.charAt(i);

            if( i > 0 && ch == password.charAt(i-1)){
                return false;
            }
            if(Character.isLowerCase(ch)){
                isLow = true;
            }
            if(Character.isUpperCase(ch)){
                isUp = true;
            }
            if(ch >= '0' && ch <= '9'){
                isNum = true;
            }
            if(ch == '!' || ch == '@' ||ch == '#' ||ch == '%' ||ch == '^' ||ch == '&' ||ch == '*' ||ch == '(' ||ch == ')' ||ch == '-' ||ch == '+' ||ch == '$'){
                isSpe = true;
            }
        }

        if(isLow && isUp && isNum && isSpe ){
            return true;
        }
        return false;
    }
}
