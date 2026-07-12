public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    int number;
		
    if (value.isEmpty())  {
		
        number = 0;
			
    
		}
    else  {
		
        String newstr;
			
        if (value.length() > 4)  {
			
            newstr = value.substring(value.length()-4);
				
        
			}
        else  {
			
            newstr = value;
				
        
			}
        number = Integer.valueOf(newstr, 10);
			
    
		}
    int modulo = number % 1000;
		
    if (modulo >= 100)  {
		
        buffer.append (unitProcessor.getName (number / 100));
			
        buffer.append (SEPARATOR);
			
        buffer.append (SCALE.getName (EXPONENT));
			
    
		}
    String tensName = tensProcessor.getName (number % 100);
		
    if (!tensName.isEmpty() && number >= 100)  {
		
        buffer.append (SEPARATOR);
			
    
		}
    buffer.append (tensName);
		
    return buffer.toString ();
		

	}


}