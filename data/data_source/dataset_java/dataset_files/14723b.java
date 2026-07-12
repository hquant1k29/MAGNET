public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    return source.toString().substring(start, end).contains(".") && end <= source.length() ? "" : null;
		

	}


}