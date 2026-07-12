public class GPTCloneBench  {

 public static boolean areAnagrams(String one, String two)  {
	
    one = one.toLowerCase();
		
    two = two.toLowerCase();
		
    Set<Character> firstWord = one.chars().mapToObj(c -> (char) c).collect(Collectors.toSet());
		
    Set<Character> secondWord = two.chars().mapToObj(c -> (char) c).collect(Collectors.toSet());
		
    if(firstWord.equals(secondWord))  {
		
        return one.containsAll(secondWord) && secondWord.containsAll(firstWord);
			
    
		}
    return false;
		

	}


}