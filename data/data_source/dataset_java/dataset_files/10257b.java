public class GPTCloneBench  {

public CharSequence alternative10(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	    String lsText = dest.toString();
		
    
    if (lsText.length() > 0)  {
		        String insertText = source.subSequence(start, end).toString();
			
        lsText = lsText.substring(0, dstart) + insertText +lsText.substring(dend);
			
        if (!moPattern.matcher(lsText).matches())  {
			
            return "";
				
        
			}
    
		}
    return null;
		

	}


}