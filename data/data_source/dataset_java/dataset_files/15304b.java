public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String initial = dest.subSequence(0, dstart).toString();
		
    String mid = source != null ? source.toString() : "";
		
    String last = dest.subSequence(dend, dest.length()).toString();
		
    String fullText = initial + mid + last;
		
    if (Pattern.matches("^\\w*$", fullText))  {
		
        return null;
			
    
		}
    return "";
		

	}


}