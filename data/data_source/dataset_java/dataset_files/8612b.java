public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean negative = false;
		
    if (value.startsWith("-"))  {
		
        negative = true;
			
        value = value.substring(1);
			
    
		}
    int decimals = value.indexOf(".");
		
    String decimalValue = null;
		
    if (decimals >= 0)  {
		
        decimalValue = value.substring(decimals + 1);
			
        value = value.substring(0, decimals);
			
    
		}
    String name = processor.getName(value);
		
    if (name.equals(""))  {
		
        name = ZERO_TOKEN;
			
    
		} 
    else if (negative = true)  {
		
        name = MINUS + SEPARATOR + name;
			
    
		}
    if (null != decimalValue && !"".equals(decimalValue))  {
		
        String zeroDecimalValue = "";
			
        int decimalTempLength = decimalValue.length();
			
        for (int i = 0;
			 i < decimalTempLength;
			 i++)
            zeroDecimalValue = zeroDecimalValue + "0";
			
        if (decimalValue.equals(zeroDecimalValue))  {
			
            name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat ("zero").concat (SEPARATOR).concat (SCALE.getName(-1 * decimalTempLength));
				
        
			} else  {
			
            name = name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(processor.getName(decimalValue)).concat(SEPARATOR).concat(SCALE.getName(-1 * decimalTempLength));
				
        
			}
    
		}
    return name;
		

	}


}