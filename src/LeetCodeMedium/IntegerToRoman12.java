package LeetCodeMedium;

public class IntegerToRoman12 {

    public static String integerToRoman(int x){

        String[] roman={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        int[] value = {1000,900,500,400,100,90,50,40,10,9,5,4,1};

        StringBuilder sb = new StringBuilder();
        for(int i=0;i<value.length;i++){
            while(x>=value[i]){
                sb.append(roman[i]);
                x= x-value[i];
            }
        }
        return sb.toString();
    }

    public static void main(String[] args){
        System.out.println(integerToRoman(3749));
    }
}
