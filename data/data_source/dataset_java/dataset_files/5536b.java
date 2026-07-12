public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negative = false;
		
    if (value.startsWith("-"))  {
		
        negative = true;
			
        value = value.substring(1);
			
    
		}
    int decimals = value.indexOf(".");
		
    String decimalValue = null;
		
    if (0 <= decimals)  {
		
        decimalValue = value.substring(decimals + 1);
			
        value = value.substring(0, decimals);
			
    
		}
    String name = processor.getName(value);
		
    if ("".equals(name))  {
		 
        name = ZERO_TOKEN;
			  
    
		}
    else if (negative)  {
		
        name = MINUS.concat(SEPARATOR).concat(name);
			
    
		}     if(null == decimalValue || "".equals(decimalValue))  {
		
        return name;
			
    
		} 
    else  {
		
        String[] parts = decimalValue.split("");
			
        int length = parts.length;
			
        for(int i = 0;
			 i < length;
			 i++)  {
			
            if (parts[i].equals("0"))  {
				
                name = name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat("zero").concat(SEPARATOR).concat(SCALE.getName(-decimalValue.length()));
					
            
				} else  {
				
                name = name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(processor.getName(decimalValue)).concat(SEPARATOR).concat(SCALE.getName(-decimalValue.length()));
					
            
				}
        
			}
    
		}  
    return name;
		

	}


}