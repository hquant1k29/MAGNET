public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean negativeFlag = value.startsWith("-");
		
    value = negativeFlag ? value.substring(1) : value;
		
    String name = (!value.contains(".")) ? processor.getName(value) : processor.getName(value.split("\\.")[0]);
		
    name = "".equals(name) ? ZERO_TOKEN : name;
		
    name = negativeFlag ? MINUS + SEPARATOR + name : name;
		
    if(value.contains("."))  {
		
        String decimalValue = value.split("\\.")[1];
			
        name += decimalValue.matches("0+") ? SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(-decimalValue.length())
            : SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalValue) + SEPARATOR + SCALE.getName(-decimalValue.length());
			
    
		}
    return name;
		

	}


}