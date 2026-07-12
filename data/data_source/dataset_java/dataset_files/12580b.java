public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int strPos = dest.toString().indexOf('.');
		
    if (strPos >= 0 && (source.toString().contains(".") || dend <= strPos)) return "";
		
    if (dest.length() - strPos > decimalDigits) return "";
		
    else return null;
		

	}


}