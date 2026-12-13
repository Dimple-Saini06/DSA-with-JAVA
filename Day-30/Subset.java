public class Subset{
    public static void printSubset(String s, String ans, int i){
        if(i == s.length()){
            if(ans.length() == 0){
                System.out.println("null");
            }else{
                System.out.println(ans);
            }
            
            return;
        }


        printSubset(s, ans+s.charAt(i), i+1);
        printSubset(s, ans, i+1);
    }
    public static void main(String args[]){
        String s = "abc";
        printSubset(s, "",0);
    }
}