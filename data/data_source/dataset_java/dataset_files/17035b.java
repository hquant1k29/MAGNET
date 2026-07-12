public class GPTCloneBench  {

 public String getName(String value) {
	
    double number = Double.parseDouble(value);
		
    String name;
		
    if (number < 0) {
		
        number = Math.abs(number);
			
        name = MINUS + SEPARATOR + processor.getName(String.valueOf(number));
			
    
		} else  {
		
        name = processor.getName(String.valueOf(number));
			
    
		}
    return name.replaceAll(" ", SEPARATOR).replaceAll(ZERO_TOKEN, SCALE.getName((int)number));
		

	}


}