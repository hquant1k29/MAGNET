public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int dotIndex = -1;
		
    int size = dest.length();
		
    for (int j=0;
		 j < size;
		 j++)  {
		
        char c = dest.charAt(j);
			
        if (c == '.' || c == ',')  {
			
            dotIndex = j;
				
            break;
				
        
			}
    
		}
    if (dotIndex >= 0)  {
		
        if (source.equals (".") || source.equals (","))  {
			
            return "";
				
        
			}
        if (dend <= dotIndex)  {
			
            return null;
				
        
			}
        if (size - dotIndex > decimalDigits)  {
			
            return "";
				
        
			}
    
		}
    return null;
		

	}


}