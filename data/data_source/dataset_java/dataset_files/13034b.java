public class GPTCloneBench  {

public static int maxBlock(String str)  {
	
    return java.util.regex.Pattern.compile("(.)\\1*").matcher(str).results().mapToInt(m -> m.group().length()).max().orElse(0);
		

	}


}