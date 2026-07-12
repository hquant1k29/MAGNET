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
    String name;
		
    if (negative)  {
		
        name = "Minus" + SEPARATOR;
			
    
		} else  {
		
        name = "";
			
    
		}    if (decimalValue != null && !decimalValue.equals(""))  {
		
        boolean isZero = true;
			
        for (int i = 0;
			 i < decimalValue.length();
			 i++)  {
			
            if (decimalValue.charAt(i) != '0')  {
				
                isZero = false;
					
                break;
					
            
				}
        
			}
        if (isZero)  {
			
            name = name.concat("Zero").concat(SEPARATOR).concat(SCALE.getName(-decimalValue.length()));
				
        
			} else  {
			
            name = name.concat(processor.getName(decimalValue)).concat(SEPARATOR).concat(SCALE.getName(-decimalValue.length()));
				
        
			}
    
		}
    if (name.equals(""))  {
		
        name = processor.getName(value);
			
        if ("".equals(name))  {
			
            name = ZERO_TOKEN;
				
        
			}
    
		}
    return name;
		

	}


}