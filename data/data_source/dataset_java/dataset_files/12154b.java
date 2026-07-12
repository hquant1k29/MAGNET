public class GPTCloneBench  {

static String removeDuplicates2(String s)  {
	
    return s.chars().distinct().mapToObj(c -> String.valueOf((char) c)).collect(Collectors.joining());
		

	}


}