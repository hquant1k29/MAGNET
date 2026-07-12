public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String newText = (dest.length() > 0) ? dest.substring(0, dstart) + source + dest.substring(dend) : "";
		
    return (moPattern.matcher(newText).matches()) ? null : "";
		

	}


}