public class GPTCloneBench  {

public static String replace(String oldStr, String newStr, String input)  {
	
    return Pattern
            .compile(Pattern.quote(oldStr), Pattern.LITERAL)
            .matcher(input)
            .replaceAll(Matcher.quoteReplacement(newStr));
		

	}


}