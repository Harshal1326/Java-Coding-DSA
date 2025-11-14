package Subsets;

public class Stream {
    public static void main(String[] args){
        System.out.println(skip("", "baccdah")); 
        System.out.println(skips("baccapplefg"));
        System.out.println(skipAppNotApple("baccappleelapp"));
    }

    static String skip(String p, String up){
        if (up.isEmpty()) {
            return p;
        }

        char ch = up.charAt(0);
        if (ch == 'a') {
            return skip(p, up.substring(1));
        } else {
            return skip(p + ch, up.substring(1));
        }
    }

    static String skips(String up){
        if(up.isEmpty()){
            return "";
        }

        char ch = up.charAt(0);
        if(ch == 'a'){
            return skips(up.substring(5));
        }else{
            return ch + skips(up.substring(1));
        }
    }

    static String skipAppNotApple(String up){
        if(up.isEmpty()){
            return "";
        }

        if(up.startsWith("app") && !up.startsWith("apple")){
            return skipAppNotApple(up.substring(3));
        }else{
            return up.charAt(0) + skipAppNotApple(up.substring(1));
        }
    }
}

