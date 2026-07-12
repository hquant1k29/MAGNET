public class GPTCloneBench  {

 public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int dotPosition = -1;
		
    int length = dest.length();
		
    for (int i = 0;
		 i < length;
		 i++)  {
		
        char c = dest.charAt(i);
			
        if (c == '.' || c == ',')  {
			
            dotPosition = i;
				
            break;
				
        
			}
    
		}
    if (dotPosition >= 0)  {
		
        if (source.equals(".") || source.equals(","))  {
			
             return "";
				
        
			}
        if (dend <= dotPosition)  {
			
             return null;
				
        
			}
        if (length - dotPosition > decimalDigits)  {
			
            return "";
				
        
			}
    
		}
    return null;
			

	}


}