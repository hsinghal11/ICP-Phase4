package Week1;

public class Easy2 {
    public static void main(String[] args) {
        String haystack = "sadbutsad", needle = "sad";
        System.out.println(strStr(haystack, needle));
    }
    public static int strStr(String haystack, String needle) {
        int len = needle.length();
        for(int i=0; i<haystack.length()-len+1; i++){
            if(needle.equals(haystack.substring(i,i+len))){
                return i;
            }
        }
        return -1;
    }
}
