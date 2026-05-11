package dsaproblem.problems;
//find power of two if value is match then true otherwise this case false
public class powerTwo {

    public static void main(String[] args) {
        int num=16;

        if(powerOf(num))
        {
            System.out.println("power of two is present");
        }else {
            System.out.println("power of two is not present");
        }
    }

    private static boolean powerOf(int num) {
        if(num < 1)
        {
            return false;
        }else if(num ==1) {
         return true;
        }else
        {

            while (num % 2 == 0) {
                num = num / 2;
            }
            if (num == 1) {
                return true;
            } else {
                return false;
            }
        }
    }
}
