public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int dotPos = dest.toString().lastIndexOf(".", dend);
		
    if (dotPos >= 0 && (source.toString().contains(".") || dest.length() - dotPos > decimalDigits))  {
		
        return "";
			
    
		}
    return null;
		

	}


}