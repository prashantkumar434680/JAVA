import java.util.*;
public class WordOccurence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENter the paragraph:");
        String para = sc.nextLine();

        System.out.println("ENter the paragraph:");
        String word = sc.nextLine();

        String[] words = para.split("\\s+");
        int count =0;
        for(String w : words){
            if(w.equalsIgnoreCase(word))
            {
                count++;
            }
        }
        System.out.println("Count is: "+count);
    }
}
