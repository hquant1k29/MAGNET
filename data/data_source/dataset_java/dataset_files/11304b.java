public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int pos = source.toString().regionMatches(start, ".", 0, 1) ? start : -1;
		
    return pos >= dstart && pos < dend ? "" : null;
		

	}


}