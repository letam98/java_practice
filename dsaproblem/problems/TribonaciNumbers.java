package dsaproblem.problems;

public class TribonaciNumbers {
    public static void main(String[] args) {
  int num=10;

  int res =tripo(num);
        System.out.println(res);
    }

    private static int tripo(int num) {
        int res=0;
        if(num == 0)
        {
            return 0;
        }else if(num==1 || num ==2)
        {
            return 1;
        }else {
            int firstTerm=0; int secondTerm=1; int thridTerm=1;

            for(int i=2;i<num;i++) {
                res = firstTerm + secondTerm + thridTerm;
                System.out.println(res);
                firstTerm = secondTerm;
                secondTerm = thridTerm;
                thridTerm = res;
            }
        }
        return res;
    }
}
