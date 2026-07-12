public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	
    if (one.length () == two.length ())  {
		
        List<Character> oneList = one.toLowerCase().chars().sorted().mapToObj(c -> (char)c).collect(Collectors.toList());
			
        List<Character> twoList = two.toLowerCase().chars().sorted().mapToObj(c -> (char)c).collect(Collectors.toList());
			
        return oneList.equals(twoList);
			
    
		}
    return false;
		

	}


}