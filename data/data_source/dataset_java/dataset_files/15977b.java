public class GPTCloneBench  {

public CharSequence alternative8(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	    String lsText = dest.toString();
		
    if (!TextUtils.isEmpty(lsText))  {
		
        lsText = new StringBuilder(lsText).replace(dstart, dend, source.toString()).toString();
			
        if (!moPattern.matcher(lsText).matches())  {
			
            return "";
				
        
			}
    
		}
    return null;
		

	}


}