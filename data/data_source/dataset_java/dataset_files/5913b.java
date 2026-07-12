public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend) 
 {
	
    CharSequence out = super.filter (source, start, end, dest, dstart, dend);
		    if (out != null)  {
		
        source = out;
			
        start = 0;
			
        end = out.length();
			
    
		}
    int len = end - start;
		
    if (len == 0)  {
		
        return source;
			
    
		}    int dlen = dest.length();
		
    
    for (int i = 0;
		 i < dstart;
		 i++)  {
		
        if (dest.charAt(i) == '.')  {
			
            return (dlen - (i + 1) + len > digits) ? "" : new SpannableStringBuilder(source, start, end);
				
        
			}
    
		}    int currDotPosition = -1;
		
    for (int i = start;
		 i < end;
		 i++)  {
		
        if (source.charAt(i) == '.')  {
			
            currDotPosition = i;
				
            break;
				
        
			}
    
		}    if (currDotPosition != -1)  {
		
        if ((dlen - dend) + (end - (currDotPosition + 1)) > digits)  {
			
            return "";
				
        
			}
    
		}
    return  new SpannableStringBuilder (source, start, end);
		

	}


}