public class GPTCloneBench  {

 public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String sourceText = (dest.length() > 0) ? dest.subSequence(0,dstart) + source.toString() + dest.subSequence(dend, dest.length()) : "";
		
    return (moPattern.matcher(sourceText).matches()) ? null : "";
		

	}


}