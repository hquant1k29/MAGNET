public class GPTCloneBench  {

public CharSequence alternative3(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    CharSequence seq = source.subSequence(dstart, dend);
		
    if (seq.length() > 0)  {
		
        if (!moPattern.matcher(seq.toString()).matches())  {
			
            return "";
				
        
			}
    
		}
    return null;
		

	}


}