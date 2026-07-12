public class GPTCloneBench  {

static String removeDuplicates8(String s)  {
	
    return s.codePoints().distinct().mapToObj(c -> String.valueOf((char)c)).collect(Collectors.joining());
		

	}


}