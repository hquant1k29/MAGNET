public class GPTCloneBench  {

 public String getName(String value)  {
	
    number = 0;
		
    if (!"".equals(value))  {
		
        if (value.length() > 4)  {
			
            number = Integer.parseInt(value.substring(value.length() - 4));
				
        
			}
        number = Integer.parseInt(value);
			
    
		}
    number %= 1000;
		
    StringBuilder builder = new StringBuilder();
		
    if (number >= 100)  {
		
        builder.append(unitProcessor.getName(number / 100)).append(SEPARATOR).append(SCALE.getName(EXPONENT));
			
    
		}
    if (!tensProcessor.getName(number % 100).isEmpty() && (number >= 100))  {
		
        builder.append(SEPARATOR);
			
    
		}
    builder.append(tensProcessor.getName(number % 100));
		
    return builder.toString();
		

	}


}