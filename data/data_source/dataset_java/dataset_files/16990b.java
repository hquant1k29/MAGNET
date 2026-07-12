public class GPTCloneBench  {

public static boolean contains(String a, String b)  {
	
    return b.chars().distinct().allMatch(ch -> a.chars().filter(c -> c == ch).count() >= b.chars().filter(c -> c == ch).count());
		

	}


}