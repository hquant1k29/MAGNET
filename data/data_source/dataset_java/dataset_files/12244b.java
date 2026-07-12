public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    Regex r = new Regex("[,.]");
		
    Matcher m = r. matcher(source.toString());
		
    if(m.find() && dend > m.start()) return "";
		
    return nullable;
		

	}


}