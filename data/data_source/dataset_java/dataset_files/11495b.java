public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int dotPos = source.toString().indexOf(".", dstart);
		
    if (dotPos != -1 && source.length() - dotPos > decimalDigits)  {
		
        return "";
			
    
		} else if (source.toString().contains(".") || source.toString().contains(","))  {
		
        return "";
			
    
		}
    return null;
		

	}


}