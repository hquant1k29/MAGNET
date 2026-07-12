public class GPTCloneBench  {

 public static String decrypt(final String msg)  {
	
    Pattern pattern = Pattern.compile("((\\d+)(#)|(\\d))");
		
    Matcher matcher = pattern.matcher(msg);
		
    StringBuffer sb = new StringBuffer();
		
    while (matcher.find())  {
		
        String c;
			
        c = matcher.group(2) == null ? matcher.group(1) : matcher.group(2);
			
        char character = (char) ((Integer.parseInt(c) + 'a') - 1);
			
        sb.append(character);
			
    
		}
    return sb.toString();
		

	}


}