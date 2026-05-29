package practicestream.series.numeric;

import java.util.Stack;

public class Parenthesis {
    public static void main(String[] args) {
        String parenthesis="{([)}";

        Stack<Character> st=new Stack<>();

        for(int i=0;i<parenthesis.length();i++)
        {
            char ch=parenthesis.charAt(i);
            if(ch =='{' || ch == '(' || ch =='[')
            {
                st.push(ch);
                System.out.println("push data is : "+ch);
                System.out.println("stak is :" +st);
            }
            else if (ch == '}' || ch == ')' || ch == ']')
            {
                if(st.isEmpty()) {
                    System.out.println("Invalid (extra closing bracket)");
                    return;
                }

                char top =st.pop();
                System.out.println("delete top is : " +top);
                System.out.println("current is ch :" +ch);

                if((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '['))
                {
                    System.out.println("Invalid Parenthesis");
                    return;
                }
            }
        }

        if(st.isEmpty()) {
            System.out.println("Valid Parenthesis");
        } else {
            System.out.println("Invalid Parenthesis (unmatched opening)");
        }
    }
}