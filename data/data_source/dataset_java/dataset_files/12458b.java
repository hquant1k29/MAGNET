public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String result = dest.subSequence(0,dstart) + source + dest.subSequence(dend, dest.length());
		
    return moPattern.matcher(result).matches() ? new SpannableStringBuilder(result) : "";
		

	}


}