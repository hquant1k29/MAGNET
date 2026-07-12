public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int posOfDot = -1;
		
    int length = dest.length();
		
    for (int i = 0;
		 i < length;
		 i++)  {
		
        char c = dest.charAt(i);
			
        if (c == '.' || c == ',')  {
			
            posOfDot = i;
				
            break;
				
        
			}
    
		}
    if (posOfDot >= 0)  {
		
        if (source.equals (".") || source.equals (","))  {
			
            return "";
				
        
			}
        if (dend <= posOfDot)  {
			
            return null;
				
        
			}
        if (length - posOfDot > decimalDigits)  {
			
            return "";
				
        
			}
    
		}
    return null;
		

	}


}