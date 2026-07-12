public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int number;
		
    if (value.length () > 3)  {
		
        number = Integer.valueOf (value.substring (value.length () - 3), 10);
			
    
		} else  {
		
        number = Integer.valueOf (value, 10);
			
    
		}
    int hundreds = number / 100;
		
    int tens = (number % 100) / 10;
		
    int units = number % 10;
		
    if (hundreds > 0)  {
		
        buffer.append(TOKENS[hundreds - 2]);
			
        buffer.append(UNION_SEPARATOR);
			
    
		}
    if (tens > 0)  {
		
        buffer.append(TOKENS[tens - 2]);
			
    
		}
    if (tens > 0 && tens%10 > 0 || tens == 2)  {
		
        buffer.append(UNION_SEPARATOR);
			
    
		}
    if (units > 0)  {
		
        buffer.append(unitProcessor.getName (units));
			
    
		}
    return buffer.toString ();
		

	}


}