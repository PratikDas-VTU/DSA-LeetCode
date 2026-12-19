class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for(String word : words){
            for(int i = 0;i<word.length();i++){
                sb.append(word.charAt(i));
            }
            if(sb.toString().equals(s)){
                return true;
            }
            if(sb.length() > s.length()){
                return false;
            }
        }
        return false;
    }
}
