public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    if(dest.toString().contains(".") || dest.toString().contains(","))
        if(source.equals(".") || source.equals(",")) return "";
		
    if(dend < dest.length() && dest.length() - dest.toString().indexOf(".") > decimalDigits) return "";
		
    return null;
		

	}


}