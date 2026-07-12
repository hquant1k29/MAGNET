public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean isNegative = value.startsWith("-");
		
    if(isNegative) value = value.substring(1);
		
    int decimalPos = value.indexOf(".");
		
    String decimalPart = decimalPos != -1 ? value.substring(decimalPos + 1) : null;
		
    value = decimalPos != -1 ? value.substring(0, decimalPos) : value;
		
    String name = "".equals(processor.getName(value)) ? ZERO_TOKEN : processor.getName(value);
		
    name = isNegative? MINUS.concat(SEPARATOR).concat(name) : name;
		
    if(decimalPart != null && !"".equals(decimalPart))  {
		
        String zeros = decimalPart.replaceAll("[^0]", "");
			
        name += decimalPart.equals(zeros) ? SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(-decimalPart.length())
            : SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalPart) + SEPARATOR + SCALE.getName(-decimalPart.length());
			
    
		}
    return name;
		

	}


}