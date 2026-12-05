class Solution {
    public boolean checkIfPangram(String sentence) {
        
        boolean[] visited = new boolean[26];

        for (int i = 0; i < sentence.length(); i++) {
            int index = sentence.charAt(i) - 'a';
            visited[index] = true;
        }
        for(int i = 0;i<26;i++){
            if(visited[i] == false) return false;
        }
        return true;
    } 
}
