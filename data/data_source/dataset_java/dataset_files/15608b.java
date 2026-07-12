public class GPTCloneBench  {

 public String getName (String value)  {
	
    int number;
		
    if (value.length () > 3)  {
		
        number = Integer.valueOf (value.substring (value.length () - 3), 10);
			
    
		} else  {
		
        number = Integer.valueOf (value, 10);
			
    
		}
 
    int tenths = number / 10;
		
    int units = number % 10;
		
 
    StringBuilder buffer = new StringBuilder();
		
    if (tenths > 1)  {
		
        buffer.append(TOKENS[tenths - 2]);
			
        if ((tenths == 2 || tens > 2) && units > 0)  {
			
            buffer.append(UNION_SEPARATOR);
				
        
			}
    
		}
    if (units > 0)  {
		
        buffer.append(unitProcessor.getName (units));
			
    
		}
    return buffer.toString ();
		

	}


}