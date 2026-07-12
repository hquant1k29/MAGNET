public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    int number;
		
    if (value == null|| value.isEmpty())  {
		
        number = 0;
			
    
		} else  {
		
        String substringValue = value;
			
        if (value.length() > 4)  {
			
            substringValue = value.substring(value.length() - 4);
				
        
			}
        number = Integer.valueOf(substringValue, 10);
			
    
		}
    number %= 1000;
		
    if (number >= 100)  {
		
        buffer.append (unitProcessor.getName (number / 100));
			
        buffer.append (SEPARATOR);
			
        buffer.append (SCALE.getName (EXPONENT));
			
    
		}
    String tensName = tensProcessor.getName (number % 100);
		
    if (!tensName.equals("") && (number >= 100))  {
		
        buffer.append (SEPARATOR);
			
    
		}
    buffer.append (tensName);
		
    return buffer.toString ();
		

	}


}