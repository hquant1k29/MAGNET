public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String strBegin = dest.toString ().substring (0, dstart);
		
    String strAdd = source != null ? source.toString() : "";
		
    String strEnd = dest.toString ().substring (dend);
		
    String result = strBegin + strAdd + strEnd;
		
    if (!Pattern.matches ("^\\w*$", result))  {
		
        return "";
			
    
		}
    return null;
		

	}


}