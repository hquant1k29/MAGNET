public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2) {
	
    return s1.chars().boxed().sorted().collect(Collectors.toList())
        .equals(s2.chars().boxed().sorted().collect(Collectors.toList()));
		

	}


}