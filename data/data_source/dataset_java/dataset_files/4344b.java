public class GPTCloneBench  {

public CharSequence filter (CharSequence item, int startIndex, int endIndex, Spanned sections, int begin, int end)  {
	
    int pointPos = - 1;
		
    int length = sections.length ();
		
    for (int i = 0;
		
    i < length;
		 i ++)  {
		
        char letter = sections.charAt (i);
			
        if (letter == '.' || letter == ',')  {
			
            pointPos = i;
				
            break;
				
        
			}
    
		}
    if (pointPos >= 0)  {
		
        if (item.equals (".") || item.equals (","))  {
			
            return "";
				
        
			}
        if (end <= pointPos)  {
			
            return null;
				
        
			}
        if (length - pointPos > decimalDigits)  {
			
            return "";
				
        
			}
    
		}
    return null;
		

	}


}