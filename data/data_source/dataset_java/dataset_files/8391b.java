public class GPTCloneBench  {

public String findName (String value)  {
	
    StringBuilder stringBuilder = new StringBuilder ();
		
    int num;
		
    if (!value.isEmpty())  {
		
        num = value.length() > 4 ? Integer.parseInt(value.substring(value.length() - 4))
                                 : Integer.parseInt(value);
			
    
		} else  {
		
        num = 0;
			
    
		}
    num %= 1000;
		
    if (num >= 100)  {
		
        stringBuilder.append (unitProcessor.getName(num / 100) + SEPARATOR + SCALE.getName(EXPONENT));
			
    
		}
    String tensName = tensProcessor.getName (num % 100);
		
    if (!tensName.isEmpty() && num >= 100)  {
		
        stringBuilder.append (SEPARATOR);
			
    
		}
    stringBuilder.append (tensName);
		
    return stringBuilder.toString ();
		

	}


}