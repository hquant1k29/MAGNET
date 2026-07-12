public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    if (source.toString().substring(start, end).contains(",") && end <= dest.length()) return "";
		
    return null;
		

	}

}