import java.util.*;
public class Problem1 {
    public static String[] funWithAnagrams(String[] text){

        int n = text.length;
        if(n == 0)return text;
        String word1 = text[0];
        int len = 1;
        for(int i=1;i<n;i++){
            String word2 = text[i];
            if(isAnagram(word1,word2)){
                text[i] = "0000";
            }
            else{
                word1 = word2;
                len++;
            }
        }
        String[] res = new String[len];
        int k = 0;
        for(int i=0;i<n;i++){
            if(text[i] != "0000"){
                res[k++] = text[i];
            }
        }
        Arrays.sort(res);
        return res;

    }
    public static boolean isAnagram(String word1,String word2){
        if(word1.length() != word2.length())return false;
        int[] hash = new int[26];
        int n = word1.length();
        for(int i=0;i<n;i++){
            char ch1 = word1.charAt(i);
            char ch2 = word2.charAt(i);
            hash[ch1-'a']++;
            hash[ch2-'a']--;
        }
        for(int i=0;i<26;i++){
            if(hash[i]!=0)return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Problem1 pr1 = new Problem1();

        Scanner s = new Scanner(System.in);

        String[] temp = {};

        String[] res = funWithAnagrams(temp);

        for(int i=0;i<res.length;i++){
            System.out.print(res[i] + " ");
        }
    }
}

