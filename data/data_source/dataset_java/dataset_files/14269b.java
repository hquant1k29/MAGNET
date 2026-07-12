public class GPTCloneBench  {

public String determineName (String value)  {
	
    StringBuilder stBuilder = new StringBuilder ();
		
    int num = value.length() > 4 ? Integer.parseInt(value.substring(value.length() - 4)) 
                                 : value.isEmpty() ? 0 : Integer.parseInt(value);
		
    num %= 1000;
		
    if (num >= 100)  {
		
        stBuilder.append (unitProcessor.getName(num / 100)).append (SEPARATOR).append (SCALE.getName(EXPONENT));
			
    
		}
    String tensName = tensProcessor.getName(num % 100);
		
    if (! tensName.isEmpty() && num >= 100)  {
		
        stBuilder.append (SEPARATOR);
			
    
		}
    stBuilder.append (tensName);
		
    return stBuilder.toString ();
		

	}


}