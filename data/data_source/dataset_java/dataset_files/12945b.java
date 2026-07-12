public class GPTCloneBench  {

static String removeDuplicates3(String s)  {
	
    return new HashSet<>(Arrays.asList(s.split(""))).stream().collect(Collectors.joining(""));
		

	}


}