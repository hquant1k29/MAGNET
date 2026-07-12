public class GPTCloneBench  {

 public String getName (String value)  {
	
   String decimalValue = "";
		
   boolean negative = false;
		
   if (value.contains ("-"))  {
		
        negative = true;
			
        value = value.replace("-", "");
			
   
		}
   if(value.contains(".")) {
		
        String[] parts = value.split("\\.");
			
        value = parts[0];
			
        decimalValue = parts[1];
			
    
		}
   
   String name = processor.getName (value).equals("") ? ZERO_TOKEN : processor.getName(value);
		   if (negative)  {
		
        name = MINUS.concat(SEPARATOR).concat(name);
			
    
		}
    if (decimalValue.length() > 0)  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalValue) + SEPARATOR + SCALE.getName(-decimalValue.length());
			
        
    
		}
   return name;
		

	}


}