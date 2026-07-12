public class GPTCloneBench  {

public static String decrypt (final String msg)  {
	
    final StringBuffer result = new StringBuffer ();
		
    Matcher m = Pattern.compile ("((\\d\\d)(#)|(\\d))").matcher (msg);
		
    while (m.find ())  {
		
        result.append( (char) ((Integer.parseInt( m.group (m.group (2) == null ? 1:2)) + 'a') - 1) );
			
    
		}
    return result.toString();
		

	}


}