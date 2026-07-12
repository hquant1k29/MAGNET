public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int dotLoc = -1;
		
    int length = dest.length();
		
    for (int selfIter=0;
		 selfIter < length;
		 selfIter++)  {
		
        char character = dest.charAt(selfIter);
			
        if (character == '.' || character == ',')  {
			
            dotLoc = selfIter;
				
            break;
				
        
			}
    
		}
    if (dotLoc >= 0)  {
		
        if (source.equals (".") || source.equals (","))  {
			
            return "";
				
        
			}
        if (dend <= dotLoc)  {
			
            return null;
				
        
			}
        if (length - dotLoc > decimalDigits)  {
			
            return "";
				
        
			}
    
		}
    return null;
		

	}


}