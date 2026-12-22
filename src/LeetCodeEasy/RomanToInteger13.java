package LeetCodeEasy;

import java.util.HashMap;

public class RomanToInteger13 {

    public static int romanToInteger(String r){
        HashMap<Character,Integer> hm = new HashMap<>();
        hm.put('I',1);
        hm.put('V',5);
        hm.put('X',10);
        hm.put('L',50);
        hm.put('C',100);
        hm.put('D',500);
        hm.put('M',1000);

        int result=hm.get(r.charAt(r.length()-1));

        for(int i=r.length()-2;i>=0;i--){
            if(hm.get(r.charAt(i))<hm.get(r.charAt(i+1))){
                result= result-hm.get(r.charAt(i));
            } else
            {
                result= result+hm.get(r.charAt(i));}

        }
        return result;
    }

    public static void main(String[] args){
        System.out.print(romanToInteger("MCMXCIV"));
    }
}
