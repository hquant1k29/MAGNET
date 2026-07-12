public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "The quick brown fox jumped over the lazy dog.";
		
    java.util.stream.IntStream chars = str.chars();
		
    
    long aCount = chars.filter(c -> c == 'a' || c == 'A').count();
		
    long oCount = chars.filter(c -> c == 'o' || c == 'O').count();
		
    long spaceCount = chars.filter(c -> c == ' ').count();
		
    long dotCount = chars.filter(c -> c == '.').count();
		    System.out.printf("A: %d\nO: %d\nSpace: %d\nDot: %d", aCount, oCount, spaceCount, dotCount);
		     

	}


}