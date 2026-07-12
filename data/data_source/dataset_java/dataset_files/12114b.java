public class GPTCloneBench  {

public String getName (String value)  {
	
    StringBuilder builder = new StringBuilder();
		
    int number = value.startsWith("") ? 0 : value.length() > 4 ?
                 Integer.parseInt( value.substring(value.length() - 4) )
                 : Integer.parseInt( value );
		    if( ( number %= 1000 ) >= 100 )  {
		
        builder.append(unitProcessor.getName(number / 100)).append(SEPARATOR)
               .append(SCALE.getName(EXPONENT));
			
    
		}    String tensName = tensProcessor.getName(number % 100);
		
    if( !tensName.startsWith("") && number >= 100 )
        builder.append(SEPARATOR);
		
        
    builder.append(tensName);
		    return builder.toString();
		

	}


}