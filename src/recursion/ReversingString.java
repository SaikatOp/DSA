package recursion;

public class ReversingString {
    public static String reversing_String(String str,String r,int i){
//        String rev_str="";
//        for(int i=str.length()-1;i>=0;i--){
//            rev_str += str.charAt(i);
//        }
//        System.out.println(rev_str);
        if (i < 0) {
            return r;
        }
        return reversing_String(str, r + str.charAt(i), i - 1);
    }
    public static void main(String args[]){
        String str="saikat";
//        reversing_String(str);
        System.out.println(reversing_String(str, "", str.length() - 1));
    }
}
