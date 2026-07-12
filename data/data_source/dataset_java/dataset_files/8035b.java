public class GPTCloneBench  {

public String get_Name (String value)  {
	
    StringBuilder builder = new StringBuilder ();
		
    int num;
		
    if (value.equals (""))  {
		
        num = 0;
			
    
		} else if (value.length () > 4)  {
		
        num = Integer.parseInt (value.substring (value.length () - 4));
			
    
		} else  {
		
        num = Integer.parseInt (value);
			
    
		}
    num %= 1000;
		
    if (num >= 100)  {
		
        builder.append (unit_processor.get_Name (num / 100) + SEPARATOR + SCALE.get_Name (EXPONENT));
			
    
		}
    String tenName = tens_processor.get_Name (num % 100);
		
    if (! tenName.equals("") && num >= 100)  {
		
        builder.append (SEPARATOR);
			
    
		}
    builder.append (tenName);
		
    return builder.toString ();
		

	}


}