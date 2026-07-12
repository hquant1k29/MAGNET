public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder builder = new StringBuilder ();
		    int number = "".equals (value) ? 0 : value.length() > 4 ?
                 Integer.parseInt(value.substring (value.length () - 4)) :
                 Integer.parseInt(value);
		    if ((number %= 1000) >= 100) 
        builder.append (unitProcessor.getName (number / 100)).append (SEPARATOR)
               .append (SCALE.getName (EXPONENT));
		    String tensName = tensProcessor.getName (number % 100);
		    if (! "".equals (tensName) && number >= 100) 
        builder.append (SEPARATOR).append(tensName);
		
    else 
        builder.append (tensName);
		    return builder.toString ();
		

	}


}