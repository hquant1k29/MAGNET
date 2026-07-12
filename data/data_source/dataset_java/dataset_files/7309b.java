public class GPTCloneBench  {

public String fetchName (String value)  {
	
    String result = "";
		
    int num;
		
    if (value.isEmpty())  {
		
        num = 0;
			
    
		} else if (value.length () > 4)  {
		
        num = Integer.valueOf (value.substring (value.length () - 4), 10);
			
    
		} else  {
		
        num = Integer.valueOf (value, 10);
			
    
		}
    num %= 1000;
		
    if (num >= 100)  {
		
        result += unitProcessor.getName (num / 100) + SEPARATOR + SCALE.getName (EXPONENT);
			
    
		}
    String tensName = tensProcessor.getName (num % 100);
		
    if (!tensName.isEmpty() && num >= 100)  {
		
        result += SEPARATOR;
			
    
		}
    result += tensName;
		
    return result;
		

	}


}