public class GPTCloneBench  {

public String getName (String input)  {
	
    boolean isNegative = input.startsWith("-");
		
    if (isNegative) input = input.substring(1);
		
    int decimalPosition = input.indexOf (".");
		
    String decimalPart = (decimalPosition >= 0) ? input.substring(decimalPosition + 1) : null;
		
    input = (decimalPosition >= 0) ? input.substring(0, decimalPosition) : input;
		
    String name = ("".equals(processor.getName(input))) ? ZERO_TOKEN : processor.getName(input);
		
    if (isNegative) name = MINUS + SEPARATOR + name;
		
    if (null != decimalPart && !decimalPart.isEmpty())  {
		
        String allZeroDecimal = new String(new char[decimalPart.length()]).replace('\0', '0');
			
        String decimalName = SCALE.getName(- decimalPart.length());
			
        name += (decimalPart.equals(allZeroDecimal)) ? SEPARATOR + UNION_AND + SEPARATOR + "zero"+ SEPARATOR + decimalName : SEPARATOR + UNION_AND + SEPARATOR +processor.getName(decimalPart) + SEPARATOR + decimalName;
			
    
		}
    return name;
		

	}


}