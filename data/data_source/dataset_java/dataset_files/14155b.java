public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String s = dest.subSequence(0, dstart)+source.toString()+dest.subSequence(dend, dest.length());
		
    if(Pattern.compile("^[a-zA-Z0-9 ]*$").matcher(s).matches()) return s;
		
    return "";
		

	}


}