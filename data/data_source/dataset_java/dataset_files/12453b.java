public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    for (int i = 0;
		 i < dest.length();
		 i++)  {
		
        if (dest.charAt(i) == '.' || dest.charAt(i) == ',')  {
			
            if(source.equals(".") || source.equals(",")) return "";
				
            if (i <= dend && (dest.length() - i > decimalDigits)) return "";
				
        
			}
    
		}
    return null;
		

	}


}