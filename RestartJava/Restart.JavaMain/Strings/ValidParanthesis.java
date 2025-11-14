import java.util.Stack;

public class ValidParanthesis {
    public static void main(String[] args) {
        String str = "{[()]}";
        System.out.println("Paranthesis+ " + str);
        System.out.println(isValid(str));

    }

    static boolean isValid(String str){
        Stack<Character> stack = new Stack<>();

        for(char ch : str.toCharArray()){
            if(ch == '{' || ch == '[' || ch == '('){
                stack.push(ch);
            }else {
                if(stack.isEmpty()){
                    return false;
                }

                char top = stack.pop();
                if((ch == '}' && top != '{') ||
                   (ch == ']' && top != '[') ||
                   (ch == ')' && top != '(')){
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
