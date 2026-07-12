public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String input = source.toString();
		
    boolean containsDot = input.contains(".") || input.contains(",");
		
    if (containsDot && dest.length() - input.indexOf(".") > decimalDigits)  {
		
        return "";
			
    
		}
    return null;
		

	}


}