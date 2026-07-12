public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String word = "a b c";
		
    long spaceCount = word.chars().filter(ch -> ch == ' ').count();
		
    System.out.println ("Spaces in string: " + spaceCount);
		

	}


}