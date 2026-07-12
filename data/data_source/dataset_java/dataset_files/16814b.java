public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int destStart, int destEnd)  {
	
    StringBuilder builder = new StringBuilder(dest);
		
    String incomingText = source.toString();
		
    builder.replace(destStart, destEnd, incomingText);
		
    if(!Pattern.compile("^[a-zA-Z0-9 ]*$").matcher(builder).matches()) return "";
		
    return null;
		

	}


}