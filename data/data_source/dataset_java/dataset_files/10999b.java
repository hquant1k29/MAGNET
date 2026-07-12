public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	
    return one.length() == two.length() && one.toLowerCase().chars().sorted().boxed().collect(Collectors.toList()).equals(two.toLowerCase().chars().sorted().boxed().collect(Collectors.toList()));
		

	}


}