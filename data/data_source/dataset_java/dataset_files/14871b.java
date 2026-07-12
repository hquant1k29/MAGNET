public class GPTCloneBench  {

public String getName(String value)  {
	
    int number = "".equals(value) ? 0 : (value.length() > 4 ? Integer.parseInt(value.substring(value.length() - 4)) : Integer.parseInt(value));
		
    number %= 1000;
		
    StringBuilder sBuild = new StringBuilder();
		
    if (number >= 100)  {
		
        sBuild.append(unitProcessor.getName(number / 100)).append(SEPARATOR).append(SCALE.getName(EXPONENT));
			
    
		}
    if (!"".equals(tensProcessor.getName(number % 100)) && (number >= 100))  {
		
        sBuild.append(SEPARATOR);
			
    
		}
    sBuild.append(tensProcessor.getName(number % 100));
		
    return sBuild.toString();
		

	}


}