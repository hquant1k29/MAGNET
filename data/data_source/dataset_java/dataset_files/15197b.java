public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String lsText = dest.toString ();
		
    lsText = (lsText.length() > 0) ? lsText.substring(0,dstart) + source + lsText.substring(dend) : "";
		
    return (moPattern.matcher(lsText).matches()) ? null : "";
		

	}


}