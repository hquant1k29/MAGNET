public class GPTCloneBench  {

static String removeDuplicates4(String s)  {
	
    return Stream.of(s.split("")).distinct().collect(Collectors.joining());
		

	}


}