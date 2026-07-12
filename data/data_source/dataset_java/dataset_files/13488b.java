public class GPTCloneBench  {

public String determineName(String value)  {
	
    boolean negativeCheck = value.startsWith("-") ? true : false;
		
    value = negativeCheck ? value.substring(1) : value;
		
    String decimalPart = value.contains(".") ? value.split("\\.")[1] : "";
		
    value = value.contains(".") ? value.split("\\.")[0] : value;
		
    String name = processor.process(value);
		
    name = name.equals("") ? ZERO_TOKEN : negativeCheck ? MINUS + SEPARATOR + name : name;
		
    if (!(decimalPart == null || decimalPart.equals("")))  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.process(decimalPart);
			
    
		}
    return name;
		

	}


}