public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negative = value.startsWith("-");
		
    if (negative) value = value.substring(1);
		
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
			
    
		}
    if (!(null == decimalValue || "".equals(decimalValue)))  {
		
        StringBuilder sb = new StringBuilder(name);
			
        sb.append(SEPARATOR).append(UNION_AND).append(SEPARATOR);
			
        if (decimalValue.matches("^[0]+$"))  {
			
            sb.append("zero").append(SEPARATOR);
				
        
			} else  {
			
            for (String decimal : decimalValue.split(""))  {
				
                if (decimal.equals("0"))
                    sb.append("zero").append(SEPARATOR);
					
                else
                    sb.append(processor.getName(decimal)).append(SEPARATOR);
					
            
				}
        
			}
        sb.append(SCALE.getName(-decimalValue.length()));
			
        name = sb.toString();
			
    
		}
    return name;
		

	}


}