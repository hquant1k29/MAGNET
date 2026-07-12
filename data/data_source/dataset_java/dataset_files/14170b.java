public class GPTCloneBench  {

public String getName (String value)  {
	
    StringBuilder builder = new StringBuilder();
		
    int number = 0;
		    switch ( value )  {
		
        case "":
            break;
			
        default:
            if ( value.length() > 4 )  {
			
            number = Integer.parseInt( value.substring(value.length() - 4) );
				
            
			} else  {
			
            number = Integer.parseInt( value );
				
            
			}
    
		}
    if( ( number %= 1000 ) >= 100 )  {
		
        builder.append(unitProcessor.getName(number / 100)).append(SEPARATOR)
               .append(SCALE.getName(EXPONENT));
			
    
		}
    String tensName = tensProcessor.getName(number % 100);
		
    builder.append(( !"".equals (tensName) && number >= 100 ) ? SEPARATOR : "")
           .append(tensName);
		    return builder.toString();
		

	}


}