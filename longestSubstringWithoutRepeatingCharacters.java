import java.util.HashSet;
import java.util.Scanner;
public class longestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        Scanner jk=new Scanner(System.in);
        System.out.print("Enter the String: ");
        String s=jk.nextLine();
        System.out.print("The longest Substring is: "+maxlen(s));
    }
    private static int maxlen(String s){
        int l=0;
        int r=0;
        int maxlen=0;
        HashSet <Character>set=new HashSet<>();
        while(r<s.length()){
          if(!set.contains(s.charAt(r))){
            set.add(s.charAt(r));
            r++;
            maxlen=Math.max(set.size(),maxlen);
          }
          else{
            set.remove(s.charAt(l));
            l++;
          }
        }
        return maxlen;
    }
}
