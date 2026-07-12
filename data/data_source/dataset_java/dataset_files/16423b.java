public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    for (int i = dstart;
		 i <= dend;
		 i++)  {
		
        char c = dest.charAt(i);
			
        if (c == '.' || c == ',')  {
			
            int digits = dest.length() - i;
				
            return digits > decimalDigits ? "" : null;
				
        
			}
    
		}
    return null;
		

	}


}