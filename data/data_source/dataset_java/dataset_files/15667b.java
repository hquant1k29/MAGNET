public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	
    one = one.toLowerCase();
		
    two = two.toLowerCase();
		
    return one.chars().mapToObj(c -> (char) c).sorted().collect(Collectors.toList())
            .equals(two.chars().mapToObj(c -> (char) c).sorted().collect(Collectors.toList()));
		

	}


}