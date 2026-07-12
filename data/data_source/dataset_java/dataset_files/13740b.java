public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String textToCheck = (dest.length() != 0) ? dest.substring(0,dstart) + source.toString() + dest.substring(dend) : "";
		
    return moPattern.matcher(textToCheck).matches() ? null : "";
		

	}


}