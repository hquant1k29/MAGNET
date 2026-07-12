public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String finalDest = dest.toString().replace(dest.subSequence(dstart, dend), source);
		
    return moPattern.matcher(finalDest).matches() ? finalDest : "";
		

	}


}