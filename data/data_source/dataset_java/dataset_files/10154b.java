public class GPTCloneBench  {

public static String decrypt (final String msg)  {
	
    String str="";
		
    final Pattern regex = Pattern.compile ("((\\d\\d)(#)|(\\d))");
		
    final Matcher matcher = regex.matcher (msg);
		
    while (matcher.find ())  {
		
        str+=(char) ((Integer.parseInt (matcher.group (matcher.group (2) == null ? 1:2)) + 'a') - 1);
			
    
		}
    return str;
		

	}


}