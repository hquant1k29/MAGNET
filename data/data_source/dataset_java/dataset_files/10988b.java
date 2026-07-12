public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean negative = false;
		
    if (value.contains ("-"))  {
		
        negative = true;
			
        value = value.split("-")[1];
			
    
		}
    int decimals = value.indexOf (".");
		
    String decimalValue = decimals >= 0 ? value.split("\\.")[1] : null;
		
    value = value.split("\\.")[0];
		    String name = processor.getName (value).equals("") ? ZERO_TOKEN : processor.getName(value);
		
    
    if (negative)  {
		
        name = MINUS.concat (SEPARATOR).concat (name);
			
    
		}
    if (decimalValue != null && decimalValue.length() > 0)  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName (decimalValue) + SEPARATOR + SCALE.getName (-decimalValue.length());
			
    
		}
    return name;
		

	}


}