public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String str = dest.toString();
		
    str = str.substring(0, dstart) + source + str.substring(dend);
		
    return moPattern.matcher(str).matches() ? str : "";
		

	}


}