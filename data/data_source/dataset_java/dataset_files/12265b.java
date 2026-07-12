public class GPTCloneBench  {

public static void countString (String str)  {
	
    IntStream distinctCharacters = str.chars().distinct();
		
    distinctCharacters.forEach(ch ->  {
		
        long count = str.chars().filter(c -> c == ch).count();
			
        System.out.println("Number of Occurrence of '" + (char)ch + "' is: " + count);
			
    
		});
		

	}


}