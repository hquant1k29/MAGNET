public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    StringBuilder filtered = new StringBuilder(dest.toString());
		
    String replacement = source != null ? source.toString() : "";
		
    filtered.replace(dstart, dend, replacement);
		
    if (Pattern.compile("^[a-zA-Z0-9 ]*$").matcher(filtered).matches())  {
		
        return null;
			
    
		} else  {
		
        return "";
			
    
		}

	}


}