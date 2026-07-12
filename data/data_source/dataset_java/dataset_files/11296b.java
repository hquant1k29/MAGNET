public class GPTCloneBench  {

public String getName(String value)  {
	
    String name = "";
		
    int number;
		
    if ("".equals(value))  {
		
        number = 0;
			
    
		} else if (value.length() > 4)  {
		
        number = Integer.parseInt(value.substring(value.length() - 4));
			
    
		} else  {
		
        number = Integer.parseInt(value);
			
    
		}
    number %= 1000;
		
    if (number >= 100)  {
		
        name += unitProcessor.getName(number / 100) + SEPARATOR + SCALE.getName(EXPONENT);
			
    
		}
    String tensName = (!tensProcessor.getName(number % 100).equals("") && number >= 100) ? SEPARATOR : "";
		
    return name + tensName + tensProcessor.getName(number % 100);
		

	}


}