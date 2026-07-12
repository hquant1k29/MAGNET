public class GPTCloneBench  {

private static boolean isPermutation(String a, String b)  {
	
    return new HashSet<>(Arrays.asList(a.split(""))).equals(new HashSet<>(Arrays.asList(b.split(""))));
		

	}


}