public class GPTCloneBench  {

 public static boolean isAnagram(String a, String b)  {
	
    return a.toLowerCase().chars().boxed().sorted().collect(Collectors.toList()).equals(b.toLowerCase().chars().boxed().sorted().collect(Collectors.toList()));
		

	}


}