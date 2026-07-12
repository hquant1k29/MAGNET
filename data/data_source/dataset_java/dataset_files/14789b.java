public class GPTCloneBench  {

 public static int maxBlock(String str)  {
	
    return str.isEmpty() ? 0 : java.util.regex.Pattern.compile("(.)\\1*").matcher(str).results().mapToInt(java.util.regex.MatchResult::end).max().orElse(1);
		

	}


}