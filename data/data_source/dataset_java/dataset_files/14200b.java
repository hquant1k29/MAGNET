public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negative = false;
		
    if (value.charAt(0) == '-')  {
		
        negative = true;
			
        value = value.substring(1);
			
    
		}
    int decimalsIdx = value.indexOf(".");
		
    String decimalPart = decimalsIdx != -1 ? value.substring(decimalsIdx + 1) : null;
		
    String integerPart = decimalsIdx != -1 ? value.substring(0, decimalsIdx) : value;
		
    String nameOfIntegerPart = processor.getName(integerPart);
		
    nameOfIntegerPart = nameOfIntegerPart.isEmpty() ? ZERO_TOKEN : nameOfIntegerPart;
		
    nameOfIntegerPart = (negative ? MINUS + SEPARATOR: "") + nameOfIntegerPart;
		
    if (decimalPart != null && !decimalPart.isEmpty())  {
		
        nameOfIntegerPart += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalPart)+ SEPARATOR + SCALE.getName(decimalPart.length() * (-1));
			
    
		}
    return nameOfIntegerPart;
		

	}


}