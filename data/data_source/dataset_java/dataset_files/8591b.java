public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int number;
		
    if (value == null || value.length() == 0)  {
		
        number = 0;
			
    
		} else  {
		
        String substring = "";
			
        int startIdx = 0;
			
        int len = value.length();
			
        if (len > 4)  {
			
            substring = value.substring(len-4);
				
            startIdx = len - 4;
				
        
			}
        else  {
			
            substring = value;
				
        
			}
        number = Integer.valueOf(substring, 10);
			
    
		}
    number = number % 1000;
		
    if (number >= 100)  {
		
        buffer.append (unitProcessor.getName (number / 100));
			
        buffer.append (SEPARATOR);
			
        buffer.append (SCALE.getName (EXPONENT));
			
    
		}
    String tensName = tensProcessor.getName (number % 100);
		
    if (!tensName.isEmpty() && (number >= 100))  {
		
        buffer.append (SEPARATOR);
			
    
		}
    buffer.append (tensName);
		
    return buffer.toString ();
		

	}


}