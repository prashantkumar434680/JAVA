public class Paragraph {
	int WordOccurence(String para, String word){
		return para.split(word).length - 1;
	}
    public static void main(String[] args) {
        Paragraph ob = new Paragraph();
		String para = """
		       Twinkle, twinkle, little star,
               How I wonder what you are!
               Up above the world so high,

               Like a diamond in the sky.
               When the night is dark and deep,
               You shine down while others sleep.

               Guiding dreams with gentle light,
               A beacon glowing through the night.
               Twinkle, twinkle, little star,

               How I wonder what you are!
               n the heavens vast and wide,
               You’re a mystery none can hide.""";
        System.out.println(ob.WordOccurence(para,"you"));			   
    }
}