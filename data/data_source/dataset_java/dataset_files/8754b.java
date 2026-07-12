public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    int number;
		
    if (value == null || value.length() == 0)  {
		
        number = 0;
			
    
		}
    else  {
		
        String substring = value.substring(value.length() > 4 ? value.length() - 4 : 0);
			
        number = Integer.valueOf(substring, 10);
			
    
		}
    int modulo = number % 1000;
		
    if (modulo >= 100)  {
		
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