package Recursion;

public class Recursion {

    public int factorial(int n) {
        if (n == 1) return 1;
        return n * factorial(n-1);
    }

    public int fibonacci(int n) {
        if (n == 0 || n == 1) return n;
        return fibonacci(n-1) + fibonacci(n-2);
    }

    public int powerN(int n, int base) {
        if (base == 1) return n;
        return n * powerN(n, base-1);
    }

    public int count11(String s) {
        if (!s.contains("11")) return 0;
        return 1 + count11(s.replaceFirst("11", ""));
    }

    public int strCount(String str, String sub){
        if (!str.contains(sub)) return 0;
        return 1 + strCount(str.replaceFirst(sub, ""), sub);
    }

    public boolean array220(int[] nums, int index){
        if (index == nums.length - 1 || nums.length == 0) return false;
        if (nums[index+1] == 10*nums[index]) return true;
        return array220(nums, index+1);
    }

    public boolean strCopies(String str, String sub, int n){
        if (n == 0) return true;
        if (str.length() < sub.length()) return false;
        if (str.substring(0, sub.length()).equals(sub)) n--;
        return strCopies(str.substring(1), sub, n);
    }

    public boolean array6(int[] nums, int index){
        if (index == nums.length) return false;
        if (nums[index] == 6) return true;
        return array6(nums, index + 1);
    }

    public int countX(String str) {
        if (str.isEmpty()) return 0;
        return (str.charAt(0) == 'x' ? 1 : 0) + countX(str.substring(1));
    }

    public int strDist(String str, String sub){
        int subLen = sub.length(), len = str.length();

        if (len < subLen) return 0;

        if (str.equals(sub)) return len;

        if (str.substring(0, subLen).equals(sub) && str.substring(len - subLen).equals(sub)) return len;

        return Math.max(strDist(str.substring(1), sub), strDist(str.substring(1, len - 1), sub));
    }

    public int triangle(int rows){
        if (rows == 0) return 0;
        return rows + triangle(rows-1);
    }

    public String stringClean(String str){
        if (str.length() <= 1) return str;
        if (str.charAt(0) == str.charAt(1)) {
            str = str.substring(1);
            return stringClean(str);
        }
        return str.charAt(0) + stringClean(str.substring(1));
    }

    public String pairStar(String str){
        if (str.length() <= 1) return str;
        if (str.charAt(0) == str.charAt(1)){
            str = str.charAt(0) + "*" + str.substring(1);
            return  pairStar(str);
        }
        return str.charAt(0) + pairStar(str.substring(1));
    }

    public String allStar(String str){
        if (str.length() <= 1) return str;
        str = str.charAt(0) + "*" + str.substring(1);
        return str.substring(0, 2) + allStar(str.substring(2));
    }

    public boolean nestParen(String str){
        if (str.isEmpty()) return true;
        int len = str.length();
        if (str.charAt(0) == '(' && str.charAt(len - 1) == ')') return nestParen(str.substring(1, len-1));
        return false;
    }

    public int sumDigits(int n){
        if (n == 0) return 0;
        return n % 10 + sumDigits(n/10);
    }
}
