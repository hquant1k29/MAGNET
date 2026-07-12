public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean negative = false;
		
    String name = "";
		    if (value.startsWith ("-"))  {
		
        negative = true;
			
        value = value.substring (1);
			
    
		}    int decimals = value.indexOf (".");
		 
    String decimalValue = null;
		     if (0 <= decimals)  {
		
        decimalValue = value.substring (decimals + 1);
			
        value = value.substring (0, decimals);
			
    
		}    name = processor.getName(value);
		     if("".equals(name))  {
		 
        name = ZERO_TOKEN;
			
    
		} else  {
		 
        if(negative)  {
			
            name = MINUS.concat(SEPARATOR).concat(name);
				 
        
			}
    
		}    if(decimalValue != null && ! "".equals(decimalValue))  {
		 
        String zeroDecimalValue = "";
			         for(int i = 0;
			 i < decimalValue.length();
			 i++)  {
			
            zeroDecimalValue = zeroDecimalValue + "0";
				 
        
			}        if(decimalValue.equals(zeroDecimalValue))  {
			
            name += SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(-decimalValue.length());
				 
        
			} else  {
			
            name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalValue) + SEPARATOR + SCALE.getName(-decimalValue.length());
				 
        
			}
    
		}    return name;
		 

	}


}