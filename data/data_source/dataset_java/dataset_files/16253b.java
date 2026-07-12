public class GPTCloneBench  {

 public static String getName (String fetchvalue)  {
	
    boolean negative = false;
		
    int decimals = -1;
		
    String decimalValue = null;
		
    if(fetchvalue.startsWith("-")) {
		
        negative = true;
			
        fetchvalue = fetchvalue.substring(1);
			
    
		}
    if(fetchvalue.contains(".")) {
		
        decimals = fetchvalue.indexOf(".");
			
        decimalValue = fetchvalue.substring(decimals + 1);
			
        fetchvalue = fetchvalue.substring(0, decimals);
			
    
		}
    String name = processor.getName(fetchvalue);
		
    if("".equals(name))
        name = ZERO_TOKEN;
		
    else if(negative)
        name = MINUS + SEPARATOR + name;
		    if(decimalValue != null && ! decimalValue.equals("")) {
		
        String zeroDecimalValue = "";
			
        for(int i=0;
			 i<decimalValue.length();
			 i++) {
			
            zeroDecimalValue += "0";
				
        
			}
        if(decimalValue.equals(zeroDecimalValue))
            name += SEPARATOR + UNION_AND + SEPARATOR + "zero"
                        + SEPARATOR + SCALE.getName(-decimalValue.length());
			
        else
            name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalValue)
                        + SEPARATOR + SCALE.getName(-decimalValue.length());
			
    
		}
    return name;
	}


}