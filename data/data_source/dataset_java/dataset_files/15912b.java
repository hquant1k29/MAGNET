public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String word = "a b c";
		
    int spaceCount = (int) word.chars().mapToObj(i -> (char) i).filter(c -> c == ' ').count();
		
    System.out.println ("Spaces in string: " + spaceCount);
		

	}


}