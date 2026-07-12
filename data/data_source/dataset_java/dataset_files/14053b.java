public class GPTCloneBench  {

public CharSequence alternative9(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	    StringBuilder lsText = new StringBuilder(dest.toString());
		
    
    if (lsText.length() > 0)  {
		
        lsText.append(source.subSequence(start, end));
			
        if (!moPattern.matcher(lsText.toString()).matches())  {
			
            return "";
				
        
			}
    
		}
    return null;
		

	}


}