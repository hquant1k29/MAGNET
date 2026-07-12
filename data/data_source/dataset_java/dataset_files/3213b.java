public class GPTCloneBench  {

 public String getName (String value)  {
	 
    StringBuilder buff = new StringBuilder ();
		 
    int num;
		 
    if (value == "")  {
		 
        num = 0;
			 
    
		} 
    else if (value.length () > 4)  {
		 
        num = Integer.valueOf (value.substring (value.length () - 4), 10);
			 
    
		} 
    else  {
		 
        num = Integer.valueOf (value, 10);
			 
    
		} 
    num %= 1000;
		 
    if (num >= 100)  {
		 
        buff.append (unitProcessor.getName (num / 100));
			 
        buff.append (SEPARATOR);
			 
        buff.append (SCALE.getName (EXPONENT));
			 
    
		} 
    String tensName = tensProcessor.getName (num % 100);
		 
    if (! tensName.equals ("") && (num >= 100))  {
		 
        buff.append (SEPARATOR);
			 
    
		} 
    buff.append (tensName);
		 
    return buff.toString ();
		 

	}


}