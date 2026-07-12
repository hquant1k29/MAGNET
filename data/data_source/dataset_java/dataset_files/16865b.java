public class GPTCloneBench  {

static String removeDuplicates(String s)  {
	
    return new LinkedHashSet<>(Arrays.asList(s.split(""))).stream()
            .collect(Collectors.joining());
		

	}


}