public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String result = dstart>0?dest.subSequence(0,dstart).toString():"";
		
    result += source+dest.subSequence(dend, dest.length());
		
    return moPattern.matcher(result).matches() ? result : "";
		

	}


}