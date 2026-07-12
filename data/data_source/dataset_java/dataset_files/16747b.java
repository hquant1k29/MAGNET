public class GPTCloneBench  {

 public String getName (String value)  {
	
    int number;
		
    if (value.length () > 3)  {
		
        number = Integer.parseInt (value.substring (value.length () - 3), 10);
			
    
		} else  {
		
        number = Integer.parseInt (value, 10);
			
    
		}
 
    int tenths = number / 10;
		
    int units = number % 10;
		
 
    StringBuilder buffer = new StringBuilder();
		
    if (tenths > 1)  {
		
        buffer.append(TOKENS[tenths - 2]);
			
        if (tenths % 10 != 0 && units > 0)  {
			
            buffer.append(UNION_SEPARATOR);
				
        
			}
    
		}
    if (units > 0)  {
		
        buffer.append(unitProcessor.getName (units));
			
    
		}
    return buffer.toString ();
		

	}


}