class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        int[] freq = new int[26]; //26 char hote h
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++; //s me char ki freq badhao
            freq[t.charAt(i)-'a']--; //t me char ki freq giraao            
        }
        for(int i=0;i<26;i++){
            if(freq[i]!=0) return false; //if anagram saare characters should get zero
        }
        return true;
    }
}