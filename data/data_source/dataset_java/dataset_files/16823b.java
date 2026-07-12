public class GPTCloneBench  {

 public String getName (String value)  {
	
   String name;
		
   boolean negative = false;
		
   
   int decimals = value.indexOf(".");
		
   if (decimals > 0) 
    {
		
	   String decimalValue = value.substring(decimals + 1);
			
	   value = value.substring(0, decimals);
			
	   name = processor.getName(value);
			
	   
	   if ("".equals(name)) 
		   name = ZERO_TOKEN;
			
	   else if (negative) 
		   name = MINUS.concat(SEPARATOR).concat(name);
			
	   
	   if (!("".equals(decimalValue)))
	    {
			
		   String zeroDecimalValue = "";
				
		   for (int i = 0;
				 i < decimalValue.length();
				 i++)
		    {
				
			   zeroDecimalValue = zeroDecimalValue + "0";
					
		   
				}
		   if (decimalValue == zeroDecimalValue)
			   name = name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat("zero").concat(SEPARATOR).concat(SCALE.getName(-decimalValue.length()));
				
		   else 
			   name = name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(processor.getName(decimalValue)).concat(SEPARATOR).concat(SCALE.getName(-decimalValue.length()));
				
	   
			}
   
		}
   else 
    {
		
	   negative = (value.charAt(0) == '-');
			
	   name = processor.getName(value);
			
	   
	   if ("".equals(name))
		   name = ZERO_TOKEN;
			
	   else if (negative) 
		   name = MINUS.concat(SEPARATOR).concat(name);
			
   
		}
   
   return name;
		

	}


}