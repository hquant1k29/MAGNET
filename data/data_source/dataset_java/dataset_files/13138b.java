public class GPTCloneBench  {

public String getName (String value)  {
	
    StringBuilder builder = new StringBuilder ();
		
    int number;
		
    number = value.equals("") ? 0 : 
              value.length () > 4 ?
              Integer.parseInt (value.substring (value.length () - 4)) : 
              Integer.parseInt (value);
		
    number %= 1000;
		
    if (number >= 100)  {
		
        builder.append (unitProcessor.getName (number / 100)).append (SEPARATOR)
               .append (SCALE.getName (EXPONENT));
			
    
		}
    String tensName = tensProcessor.getName (number % 100);
		
    if (! "".equals (tensName) && number >= 100) builder.append (SEPARATOR);
		
    builder.append (tensName);
		
    return builder.toString ();
		

	}


}