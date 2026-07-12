public class GPTCloneBench  {

 public static String getName (String value)  {
	
    boolean negative = false;
		
    //Check for negative
    if (value.startsWith ("-"))  {
		
        negative = true;
			
        //remove the negative character
        value = value.substring (1);
			
    
		}
    //Check if value has decimals
    int decimals = value.indexOf (".");
		
    String decimalValue = null;
		
    if (0 <= decimals)  {
		
        //Get the decimal part of the value
        decimalValue = value.substring (decimals + 1);
			
        // Get the numerical part of the value
        value = value.substring (0, decimals);
			
    
		}
    // Get the name of the numerical part
    String name = processor.getName (value);
		
    if ("".equals (name))  {
		
        // If numerical part is 0
        name = ZERO_TOKEN;
			
    
		} else if (negative)  {
		
        // If numerical part is negative
        name = MINUS.concat (SEPARATOR).concat (name);
			
    
		}
    if (! (null == decimalValue || "".equals (decimalValue)))  {
		
        String zeroDecimalValue = "";
			
        // Generate a string of zeros based on the number of decimals
        for (int i = 0;
			
        i < decimalValue.length ();
			 i ++)  {
			
            zeroDecimalValue = zeroDecimalValue + "0";
				
        
			}
        if (decimalValue.equals (zeroDecimalValue))  {
			
            // If all decimals are 0
            name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat ("zero").concat (SEPARATOR).concat (SCALE.getName (- decimalValue.length ()));
				
        
			} else  {
			
            // If some of the decimals are non-zero
            name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat (processor.getName (decimalValue)).concat (SEPARATOR).concat (SCALE.getName (- decimalValue.length ()));
				
        
			}
    
		}
    return name;
		

	}


}