public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
	
    String finalString = dest.subSequence(0, dstart) + source.toString() + dest.subSequence(dend, dest.length());
		
    if(!moPattern.matcher(finalString).matches()) {
		
        return "";
			
    
		}
    return null;
		

	}


}