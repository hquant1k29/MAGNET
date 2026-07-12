public class GPTCloneBench  {

public static String decrypt (final String msg)  {
	
    final Pattern patt = Pattern.compile ("((\\d\\d)(#)|(\\d))");
		
    final Matcher matcher = patt.matcher (msg);
		
    final StringBuilder strB = new StringBuilder ();
		
    String car;
		
    while (matcher.find ())  {
		
        car = matcher.group (matcher.group (2) == null ? 1:2);
			
        strB.append ((char) (Integer.parseInt (car) + 'a' - 1));
			
    
		}
    return strB.toString ();
		

	}


}