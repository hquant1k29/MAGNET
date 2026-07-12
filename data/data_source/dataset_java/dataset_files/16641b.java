public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	 
    int idx = source.toString().lastIndexOf('.');
		
    return idx != -1 && dest.length() > idx ? "" : null;
		 

	}


}