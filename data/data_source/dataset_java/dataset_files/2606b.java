public class GPTCloneBench  {

 public String getName (String value) {
	
    StringBuilder buffer = new StringBuilder ();
		
    int number;
		 
    if(value.equals("")) {
		
        number = 0;
			
    
		} else if(value.length() > 4) {
		
        number = Integer.valueOf(value.substring(value.length()-4),10);
			
    
		} else  {
		
        number = Integer.valueOf(value,10);
			
    
		}
    number %= 1000;
		
    if(number >= 100) {
		
        buffer.append(unitPlaceName.getName(number / 100));
			
        buffer.append( SYSTEM_SEP );
			
        buffer.append( SCALE_NAME.getName(EXPONENT) );
			
    
		}
    String tensName = tensNameFinder.getName(number % 100);
		
    if(!tensName.equals("") && (number >= 100)) {
		
        buffer.append(SYSTEM_SEP);
			
    
		}
    buffer.append(tensName);
		
    return buffer.toString();
		

	}


}