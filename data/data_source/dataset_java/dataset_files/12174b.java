public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String word = "a b c";
		
    int spaceCount = word.length() - word.replace(" ", "").length();
		
    System.out.println ("Spaces in string: " + spaceCount);
		

	}


}