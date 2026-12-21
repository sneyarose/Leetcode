package LeetCodeMedium;

public class StringToInteger8 {
    public static int stringToInteger(String s){
        s=s.trim();
        int n= s.length();
        int sign =1;
        int i=0;
        long num=0;

        if(s.isEmpty()){
            return 0;
        }

        if(s.charAt(i) == '-' || s.charAt(i) == '+'){
            sign =(s.charAt(i) == '-') ? -1: 1;
            i++;
        }

        while(i<n && Character.isDigit(s.charAt(i))){
            num = (num*10 + (s.charAt(i)) - '0');
            if(num>Integer.MAX_VALUE){
                return Integer.MAX_VALUE;
            }
            if(num<Integer.MIN_VALUE){
                return Integer.MIN_VALUE;
            }
            i++;
        }
        return (int) num*sign;

    }

    public static void main(String[] args){
        System.out.println(stringToInteger("-567a"));
    }
}
