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
			
    
		}
    if (!(null == decimalValue || "".equals(decimalValue)))  {
		
        StringBuilder sb = new StringBuilder(name);
			
        sb.append(SEPARATOR).append(UNION_AND).append(SEPARATOR);
			
        for (int i = 0;
			 i < decimalValue.length();
			 i++)  {
			
            if (decimalValue.charAt(i) == '0') sb.append("zero").append(SEPARATOR);
				
            else sb.append(processor.getName(decimalValue)).append(SEPARATOR);
				
        
			}
        sb.append(SCALE.getName(-decimalValue.length()));
			
        name = sb.toString();
			
    
		}
    return name;
		

	}


}