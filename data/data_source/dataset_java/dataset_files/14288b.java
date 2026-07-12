public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
	
    StringBuilder sb = new StringBuilder(dest);
		
    String s = (source != null) ? source.toString() : "";
		
    sb.replace(dstart, dend, s);
		
    if(!moPattern.matcher(sb).matches()) {
		
        return "";
			
    
		}
    return null;
		

	}


}