package codingbat.W1.w2;

public class WarmUp2 {
    public String stringTimes(String str, int n) {
        String result = "";
        for (int i=0; i<n; i++) {
            result = result + str;
        }
        return result;
    }
    public String frontTimes(String str, int n) {
        int frontNum =3;
        if (frontNum>str.length()){
            frontNum=str.length();
        }
        String front = str.substring(0,frontNum);

        String res="";
        for (int i = 0; i < n; i++) {
            res=res+front;
        }
        return res;
    }
    int countXX(String str) {
        int count = 0;
        for (int i = 0; i < str.length()-1; i++) {
            if (str.substring(i, i+2).equals("xx")) count++;
        }
        return count;

    }
    boolean doubleX(String str) {
        int i = str.indexOf("x");
        if (i == -1) return false;
        if (i+1 >= str.length()) return false;
        return str.substring(i+1, i+2).equals("x");
    }
    public String stringBits(String str){
        String result="";
        for (int i = 0; i < str.length(); i+=2) {
            result +=str.charAt(i);
        }
        return result;
    }
    public String stringSplosion(String str) {
        String result = "";
        // On each iteration, add the substring of the chars 0..i
        for (int i=0; i<str.length(); i++) {
            result = result + str.substring(0, i+1);
        }
        return result;
    }
    public int last2(String str) {
        // Screen out too-short string case.
        if (str.length() < 2) return 0;

        String end = str.substring(str.length()-2);
        // Note: substring() with 1 value goes through the end of the string
        int count = 0;

        // Check each substring length 2 starting at i
        for (int i=0; i<str.length()-2; i++) {
            String sub = str.substring(i, i+2);
            if (sub.equals(end)) {  // Use .equals() with strings
                count++;
            }
        }

        return count;
    }

    public int arrayCount9(int[] nums) {
        int count=0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i]==9){
                count++;
            }
        }
        return count;
    }
    public boolean arrayFront9(int[] nums) {
        int end = nums.length;
        if (end > 4) end = 4;
        for (int i = 0; i < end; i++) {
            if (nums[i]==9){
                return true;
            }
        }return false;
    }
    public boolean array123(int[] nums) {
        for (int i = 0; i < nums.length-2; i++) {
            if (nums[i]==1&&nums[i+1]==2&&nums[i+2]==3){
                return true;
            }
        }
        return false;
    }
    public int stringMatch(String a, String b) {
        int length = Math.min(a.length(),b.length());
        int count=0;
        for (int i = 0; i < length-1; i++)
            if (a.substring(i,i+2).equals(b.substring(i,i+2)))
                count++;
        return count;
    }
}
