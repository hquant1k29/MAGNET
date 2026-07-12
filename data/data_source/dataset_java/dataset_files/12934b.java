public class GPTCloneBench  {

public static String decrypt (final String msg)  {
	
    Matcher m = Pattern.compile ("((\\d\\d)(#)|(\\d))").matcher (msg);
		
    String result ="", c;
		
    while (m.find ())  {
		
        c = m.group (m.group (2) == null ? 1:2);
			
        result += (char) ((Integer.parseInt (c) + 'a') - 1);
			
    
		}
    return result;
		

	}


}