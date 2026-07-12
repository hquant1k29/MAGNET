public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    SpannableStringBuilder ssb = new SpannableStringBuilder(dest);
		
    ssb.replace(dstart, dend, source);
		
    return moPattern.matcher(ssb).matches() ? ssb : "";
		

	}


}