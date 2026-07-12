public class GPTCloneBench  {

 
public String getName(String input)  {
	
    boolean isNegative = false;
		
    if (input.startsWith("-"))  {
		
        isNegative = true;
			
        input = input.substring(1);
			
    
		}
    int periodIndex = input.indexOf(".");
		
    String decimalVal = null;
		
    if (periodIndex >= 0)  {
		
        decimalVal = input.substring(periodIndex + 1);
			
        input = input.substring(0, periodIndex);
			
    
		}
    String name = processor.getName(input);
		
    name = name.isEmpty() ? ZERO_TOKEN : (isNegative ? MINUS + SEPARATOR + name : name);
		
    if (decimalVal != null && !decimalVal.isEmpty())  {
		
        String nullDecimalVal = decimalVal.replaceAll(".", "0");
			
        name += decimalVal.equals(nullDecimalVal) 
            ? SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(-decimalVal.length()) 
            : SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalVal) + SEPARATOR + SCALE.getName(-decimalVal.length());
			
    
		}
    return name;
		

	}


}