public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	
    one = one.toLowerCase();
		
    two = two.toLowerCase();
		
    return one.chars().filter(i -> i != 32).box().sorted().collect(Collectors.toList())
            .equals(two.chars().filter(i -> i != 32).box().sorted().collect(Collectors.toList()));
		

	}


}