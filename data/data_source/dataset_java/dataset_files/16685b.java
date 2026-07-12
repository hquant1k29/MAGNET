public class GPTCloneBench  {

public CharSequence alternative6(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	    StringBuilder text = new StringBuilder(dest.toString());
		
    
    if (!TextUtils.isEmpty(text))  {
		
        text.replace(dstart, dend, source.toString());
			
    
		}
    if (!moPattern.matcher(text.toString()).matches())  {
		
        return "";
			
    
		}
    return null;
		

	}


}