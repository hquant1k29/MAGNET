public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int dotPos = dest.toString().indexOf(".");
		
    if(dotPos > -1 && (source.equals(".") || source.equals(","))) return "";
		
    else if(dotPos > -1 && dend > dotPos)  {
		
        if(dest.toString().length() - dotPos > decimalDigits) return "";
			
    
		}
    return null;
		

	}


}