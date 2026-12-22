package LeetCodeMedium;

public class ZigzagCoversion6 {

    public  static String zigzagConversion(String s, int numRows) {

        if (numRows == 1 || s.length() <= numRows) return s;

        StringBuilder[] rows = new StringBuilder[numRows];

        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }
        int row = 0, step = 1;

        for (char c : s.toCharArray()) {
            rows[row].append(c);
            if (row == 0) {
                step = 1;
            } else if (row == numRows - 1) {
                step = -1;
            }
            row = row+ step ;
        }
        StringBuilder res= new StringBuilder();
        for(StringBuilder sb: rows){
            res.append(sb);
        }
        return res.toString();
    }

    public static void main(String[] args){
        System.out.println(zigzagConversion("paypalishiring",4));
    }

}
