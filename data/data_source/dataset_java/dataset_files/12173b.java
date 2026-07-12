public class GPTCloneBench  {

 
public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int len, dotPos = (len = dest.length()) - len;
		 // initialization with use of comma operator
    while(++dotPos < len && dest.charAt(dotPos) != '.' && dest.charAt(dotPos) != ',');
		
    return dotPos >= len || (!source.equals(".") && !source.equals(",") && dend > dotPos && len - dotPos <= decimalDigits) ? null : "";
		

	}


}