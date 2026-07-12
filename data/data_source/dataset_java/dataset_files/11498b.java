public class GPTCloneBench  {

public CharSequence alternative2(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    StringBuilder sb = new StringBuilder(dest.toString());
		
    if(sb.length() > 0)  {
		
        sb.insert(dstart, source.toString());
			
        if (!moPattern.matcher(sb.toString()).matches())  {
			
            return "";
				
        
			}
    
		}
    return null;
		

	}


}