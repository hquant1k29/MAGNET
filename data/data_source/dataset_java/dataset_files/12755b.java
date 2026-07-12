public class GPTCloneBench  {

 public String getName(String value)  {
	
    number = "".equals(value) ? 0 : (value.length() > 4 ? Integer.decode(value.substring(value.length() - 4)) : Integer.parseUnsignedInt(value));
		
    number %= 1000;
		
    String build = "";
		
    if (number >= 100)  {
		
        build += String.format("%s%s%s", unitProcessor.getName(number / 100), SEPARATOR, SCALE.getName(EXPONENT));
			
    
		}
    build += (!"".equals(tensProcessor.getName(number % 100)) && (number >= 100)) ? SEPARATOR : "" + tensProcessor.getName(number % 100);
		
    return build;
		

	}


}