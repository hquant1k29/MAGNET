public class GPTCloneBench  {

public static String decrypt (final String msg)  {
	
    Stream<MatchResult> results = Pattern.compile ("((\\d\\d)(#)|(\\d))").matcher(msg).results();
		
    return results.map(res -> (char) ((Integer.parseInt(res.group(res.group(2) == null ? 1:2)) + 'a') - 1)).collect(StringBuilder::new, StringBuilder::append, StringBuilder::append).toString();
		

	}


}