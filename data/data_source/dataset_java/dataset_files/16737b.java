public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String sourceAsString = source.toString();
		
    String originalText = dest.toString();
		
    String updatedText = originalText.substring(0, dstart) + sourceAsString + originalText.substring(dend);
		
    return moPattern.matcher(updatedText).matches() ? "" : null;
		

	}


}