public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean isNegative = value.charAt(0) == '-';
		
    int dot = value.indexOf(".");
		
    
    String intact = isNegative ? value.substring(1, dot) : value.substring(0, dot);
		
    String decimalValue = value.substring(dot != -1 ? dot + 1 : value.length());
		
    
    String name = processor.getName (intact);
		
    name = name.isEmpty () ? ZERO_TOKEN : isNegative ? MINUS.concat (SEPARATOR).concat (name) : name;
		
    
    if (!decimalValue.isEmpty ())  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName (decimalValue) + SEPARATOR + SCALE.getName(-decimalValue.length());
			
    
		}
    return name;
		

	}


}