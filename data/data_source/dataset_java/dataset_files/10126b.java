public class GPTCloneBench  {

public static boolean contains(String a, String b)  {
	
   return !b.chars().mapToObj(i -> (char)i).anyMatch(c -> !a.contains(c.toString()));
		

	}


}