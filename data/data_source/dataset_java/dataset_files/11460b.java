public class GPTCloneBench  {

static String removeDuplicates6(String s)  {
	
    return Arrays.stream(s.split("")).distinct().collect(Collectors.joining());
		

	}


}