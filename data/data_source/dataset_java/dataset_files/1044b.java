public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int delimPos = - 1;
		
    int len = dest.length ();
		
    for (int i = 0;
		
    i < len;
		 i ++)  {
		
        char c = dest.charAt (i);
			
        if (c == '-' || c == '_')  {
			
            delimPos = i;
				
            break;
				
        
			}
    
		}
    if (delimPos >= 0)  {
		
        if (source.equals ("-") || source.equals ("_"))  {
			
            return "";
				
        
			}
        if (dend <= delimPos)  {
			
            return null;
				
        
			}
        if (len - delimPos > delimiterLength)  {
			
            return "";
				
        
			}
    
		}
    return null;
		

	}


}