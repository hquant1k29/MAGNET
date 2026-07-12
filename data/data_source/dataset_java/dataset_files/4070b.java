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
		 
        name = "zero";
			
    
		} else if (negative)  {
		 
        name = "Negative" + " " + name;
			
    
		} 
    if (! (null == decimalValue || decimalValue.isEmpty ()))  {
		 
        name = name + " " + "point" + " " + processor.getName (decimalValue) + " " +  SCALE.getName (- decimalValue.length ());
			 
    
		} 
    return name;
		

	} 


}