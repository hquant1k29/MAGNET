public class GPTCloneBench  {

public CharSequence alternative4(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String lsText = "";
		
    if(dest.length() > 0)  {
		
        lsText = new StringBuilder(dest.toString()).replace(dstart, dend, source.toString()).toString();
			
        if (!moPattern.matcher(lsText).matches())  {
			
            return "";
				
        
			}
    
		}
    return null;
		

	}


}