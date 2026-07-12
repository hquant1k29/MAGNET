public class GPTCloneBench  {

public String getName(String value)  {
	
    number = (int)("".equals(value) ? 0 : (value.length() > 4 ? Integer.valueOf(value.substring(value.length() - 4)) : Integer.valueOf(value)) % 1000);
		
    StringBuilder output = new StringBuilder();
		
    if (number >= 100)  {
		
        output.append(unitProcessor.getName(number / 100) + SEPARATOR + SCALE.getName(EXPONENT));
			
    
		}
    output.append((!"".equals(tensProcessor.getName(number % 100)) && (number >= 100)) ? SEPARATOR : "").append(tensProcessor.getName(number % 100));
		
    return output.toString();
		

	}


}