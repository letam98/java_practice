package dsaproblem.problems.twosum;

public class secondway {
    public static void main(String[] args) {
        int[] a ={12,34,2,1,3,4,5,6};

        int target=9;

        for(int i=0;i<a.length;i++)
        {
            for(int j=i+1;j<a.length;j++)
            {
                if(a[i]+a[j] == target)
                {
                    System.out.println(a[i]+"  "+a[j]);
                }
            }
        }
    }
}
