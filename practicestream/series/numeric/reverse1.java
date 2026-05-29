package practicestream.series.numeric;

public class reverse1 {
    public static void main(String[] args) {
        int[] number={43,22,12,98,34};

        for(int i=number.length-1;i>=0;i--)
        {
            System.out.print(number[i]+ " ");
        }
    }
}
