package dsaproblem.twopointer;

public class palindrome {

  // Convert to lowercase
  // Remove non-alphanumeric characters
  public boolean palindrome(String s) {

    s = s.toLowerCase();
    s = s.replaceAll("[^a-z0-9]", "");

    int n = s.length();

    for (int i = 0; i < n / 2; i++) {
      if (s.charAt(i) != s.charAt(n - i - 1)) {
        return false;
      }
    }
    return true;
  }

  public static void main(String[] args) {
    palindrome p = new palindrome();
    System.out.println(p.palindrome("A man, a plan, a canal: Panama")); // true
    System.out.println(p.palindrome("race a car")); // false
  }
}