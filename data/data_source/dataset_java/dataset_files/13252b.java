public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String str = dest.toString();
		
    return (str.substring(0, dstart) + source.toString() + str.substring(dend)).matches(moPattern.pattern()) ? str : "";
		

	}


}