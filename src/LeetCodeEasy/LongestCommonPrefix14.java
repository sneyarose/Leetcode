package LeetCodeEasy;

import java.util.Arrays;

public class LongestCommonPrefix14 {

    public static String longestCommonPrefix(String[] strs){
        StringBuilder res = new StringBuilder();

        Arrays.sort(strs);

        char[] first = strs[0].toCharArray();
        char[] last= strs[strs.length-1].toCharArray();

        for(int i=0;i<first.length-1;i++){
            if(first[i]!=last[i]){
                break;
            }
        res.append(first[i]);
        }
        return res.toString();

    }

    public static void main(String[] args){
        String strs[] = {"club", "cluster","clue","clmentine"};
        System.out.println(longestCommonPrefix(strs));
    }
}
