package recursion;

//0  1 2 3 4
    public class Fibonacci {

        public static void main(String[] args) {
            int num = 6;

            int fib = fibonacci(num);
            System.out.println(fib);   // Output: 5
        }

        private static int fibonacci(int num) {
            if (num <= 1)
                return num;
//10 10-1 =9 + 10-2 =8 =17

            //number 5
            //5-4 + 5-2
            //3-1 + 3-2
            //2-1 + 2-2
            //1+0 =1
            // 2-1+ 2-2=1
            //3-1+3-2 =3
            //3-1+3-2=4

            return fibonacci(num - 1) + fibonacci(num - 2);
        }
    }

