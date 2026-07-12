public class GPTCloneBench  {

public static String decrypt (final String msg)  {
	
    StringBuilder result = new StringBuilder ();
		
    Pattern.compile ("((\\d\\d)(#)|(\\d))").matcher(msg).results().forEachOrdered(res ->
        result.append((char) ((Integer.parseInt(res.group(res.group(2) == null ? 1:2)) + 'a') - 1)));
		
    return result.toString();
		

	}


}