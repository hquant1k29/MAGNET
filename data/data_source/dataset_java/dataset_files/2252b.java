public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int positionOfDot = -1;
		
    int length = dest.length();
		
    for (int iter=0;
		 iter < length;
		 iter++)  {
		
        char character = dest.charAt(iter);
			
        if (character == '.' || character == ',')  {
			
            positionOfDot = iter;
				
            break;
				
        
			}
    
		}
    if (positionOfDot >= 0)  {
		
        if (source.equals (".") || source.equals (","))  {
			
            return "";
				
        
			}
        if (dend <= positionOfDot)  {
			
            return null;
				
        
			}
        if (length - positionOfDot > decimalDigits)  {
			
            return "";
				
        
			}
    
		}
    return null;
		

	}


}