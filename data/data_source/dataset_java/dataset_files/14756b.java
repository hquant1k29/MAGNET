public class GPTCloneBench  {

 public String getName (String value)  {
	
    int dotIndex = value.indexOf(".");
		
    String decimalValue = dotIndex != -1 ? value.split("\\.")[1] : null;
		
    boolean negative = value.startsWith("-");
		    value = negative ? value.substring(1) : value;
		
    String name = negative && !processor.getName(value).isEmpty() ? MINUS.concat (SEPARATOR).concat (processor.getName(value)) : processor.getName(value);
		
    name = name.isEmpty () ? ZERO_TOKEN : name;
		    if (decimalValue != null && !decimalValue.isEmpty())  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalValue) + SEPARATOR + SCALE.getName(-decimalValue.length());
			
    
		}
    return name;
		

	}


}