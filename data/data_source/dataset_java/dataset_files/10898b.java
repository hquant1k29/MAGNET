public class GPTCloneBench  {

public CharSequence alternative5(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	    String lsText = dest.toString();
		
    if (lsText.length() > 0)  {
		        StringBuilder stringBuilder = new StringBuilder(lsText);
			        stringBuilder.insert(dstart, source);
			        lsText = stringBuilder.toString();
			        final Matcher loMatcher = moPattern.matcher(lsText);
			
        if (!loMatcher.matches())  {
			
            return "";
				
        
			}
    
		}
    return null;
		

	}


}