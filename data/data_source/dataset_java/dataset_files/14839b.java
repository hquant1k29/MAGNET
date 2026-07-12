public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean minus = value.charAt(0) == '-';
		
    if(minus) value = value.substring(1);
		
    int pointPos = value.indexOf(".");
		
    String decimalPart = (pointPos > -1) ? value.substring(pointPos + 1) : null;
		
    value = (pointPos > -1) ? value.substring(0, pointPos) : value;
		
    String name = "".equals(processor.getName(value)) ? ZERO_TOKEN : processor.getName(value);
		
    if(minus) name = MINUS + SEPARATOR + name;
		
    if(decimalPart != null && !"".equals(decimalPart))  {
		
        String zeros = decimalPart.replaceAll("[^0]", "");
			
        if(zeros.equals(decimalPart)) name += SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(-decimalPart.length());
			
        else name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalPart) + SEPARATOR + SCALE.getName(-decimalPart.length());
			
    
		}
    return name;
		

	}


}