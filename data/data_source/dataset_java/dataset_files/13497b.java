public class GPTCloneBench  {

public static boolean contains(String a, String b)  {
	
    return b.chars().mapToObj(c -> (char)c).allMatch(a::contains);
		

	}


}