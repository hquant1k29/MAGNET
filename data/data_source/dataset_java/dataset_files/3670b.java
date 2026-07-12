public class GPTCloneBench  {

  public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int dotPosn = -1;
		
    int len = dest.length();
		
    for (int iter=0;
		 iter < len;
		 iter++)  {
		
        char c = dest.charAt(iter);
			
        if (c == '.' || c == ',')  {
			
            dotPosn = iter;
				
            break;
				
        
			}
    
		}
    if (dotPosn >= 0)  {
		
        if (source.equals (".") || source.equals (","))  {
			
            return "";
				
        
			}
        if (dend <= dotPosn)  {
			
            return null;
				
        
			}
        if (len - dotPosn > decimalDigits)  {
			
            return "";
				
        
			}
    
		}
    return null;
		

	}


}