public class GPTCloneBench  {

 public String getName (String value)  {
	 
    boolean negative = false;
		 
    if (value.startsWith ("-"))  {
		 
        negative = true;
			 
        value = value.substring (1);
			 
    
		} 
    int decimals = value.indexOf (".");
		 
    String decimalValue = null;
		 
    if (0 <= decimals)  {
		 
        decimalValue = value.substring (decimals + 1);
			 
        value = value.substring (0, decimals);
			 
    
		} 
    String name = processor.getName (value);
		 
    if (name.isEmpty ())  {
		 
        name = "Void";
			
    
		} else if (negative)  {
		 
        name = "Minus" + "_" + name;
			
    
		} 
    if (! (null == decimalValue || decimalValue.isEmpty ()))  {
		 
        name = name + "_" + "and" + "_" + processor.getName (decimalValue) +  "_" + SCALE.getName (- decimalValue.length ());
			 
    
		} 
    return name;
		

	}


}