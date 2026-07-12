public class GPTCloneBench  {

 public String getName (String value) {
	
    StringBuilder buffer = new StringBuilder ();
		
    int x;
		 
    if(value.equals("")) {
		
        x = 0;
			
    
		} else if(value.length() > 4) {
		
        x = Integer.valueOf(value.substring(value.length()-4),10);
			
    
		} else  {
		
        x = Integer.valueOf(value,10);
			
    
		}
    x %= 1000;
		
    if(x >= 100) {
		
        buffer.append(operator.getName(x / 100));
			
        buffer.append( ONES_SEPARATOR );
			
        buffer.append(STANDARD.getName(EXPONENT) );
			
    
		}
    String tensName = toTensName.getName(x % 100);
		
    if(!tensName.equals("") && (x >= 100)) {
		
        buffer.append(ONES_SEPARATOR);
			
    
		}
    buffer.append(tensName);
		
    return buffer.toString();
		

	}


}