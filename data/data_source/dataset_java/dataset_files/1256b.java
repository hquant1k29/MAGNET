public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int dotPlace = -1;
		
    int size = dest.length();
		
    for (int i = 0;
		 i < size;
		 i++)  {
		
        char c = dest.charAt(i);
			
        if (c == '.' || c == ',')  {
			
            dotPlace = i;
				
            break;
				
        
			}
    
		}
    if (dotPlace >= 0)  {
		
        if (source.equals (".") || source.equals (","))  {
			
            return "";
				
        
			}
        if (dend <= dotPlace)  {
			
            return null;
				
        
			}
        if (size - dotPlace > decimalDigits)  {
			
            return "";
				
        
			}
    
		}
    return null;
		

	}


}