package practicestream.series.numeric;

public class findSecondLargest {
    public static void main(String[] args) {
        int[] arr={23,12,46,34,122,3455};
        int largest=arr[0];
        int secondLargest=arr[0];

        for (int numbers:arr)
        {
            if(numbers > largest)
            {
                secondLargest=largest;
                largest=numbers;

            }else if(numbers < largest)
            {
                secondLargest=numbers;
            }
        }
        System.out.println(secondLargest);
    }
}
