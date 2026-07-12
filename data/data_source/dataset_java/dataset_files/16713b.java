public class GPTCloneBench  {

public static String decrypt(final String msg) throws NumberFormatException  {
	
    Matcher m = Pattern.compile ("((\\d\\d)(#)|(\\d))").matcher (msg);
		
    final StringBuffer result = new StringBuffer ();
		
    while (m.find())  {
		
        result.append( (char) (Integer.parseInt(m.group (m.group(2)==null?1:2)) + 'a' - 1));
			
    
		}
    return result.toString();
		

	}


}