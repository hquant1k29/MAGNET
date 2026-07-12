public class GPTCloneBench  {

 public String getName (String value) {
	
    StringBuilder buffer = new StringBuilder ();
		
    int no;
		 
    if(value.equals("")) {
		
        no = 0;
			
    
		} else if(value.length() > 4) {
		
        no = Integer.parseInt(value.substring(value.length()-4),10);
			
    
		} else  {
		
        no = Integer.parseInt(value,10);
			
    
		}
    no %= 1000;
		
    if(no >= 100) {
		
        buffer.append(numProcessor.getName(no / 100));
			
        buffer.append( SPLITTER );
			
        buffer.append(MEASUREMENT.getName(EXPONENT) );
			
    
		}
    String tensName = unitsProcessor.getName(no % 100);
		
    if(!tensName.equals("") && (no >= 100)) {
		
        buffer.append(SPLITTER);
			
    
		}
    buffer.append(tensName);
		
    return buffer.toString();
		

	}


}