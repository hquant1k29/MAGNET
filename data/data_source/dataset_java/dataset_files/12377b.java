public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int dotPos = source.toString().indexOf(".");
		
    if (dotPos >= 0 && (dend <= dotPos || source.length() - dotPos > decimalDigits))  {
		
        return "";
			
    
		}
    return null;
		

	}


}