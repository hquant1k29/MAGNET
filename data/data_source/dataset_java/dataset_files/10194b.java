public class GPTCloneBench  {

 public String getName(String value) {
	
    int sign = value.indexOf("-") == 0? -1: 1;
		
    String result = sign == -1? "minus": "";
		
    String[] values = value.split(".");
		
    String name = processor.getName(values[0]);
		
    result += (sign == -1? ".": "") + (name.equals("")? "zero": name);
		
    if(values.length > 1 && !values[1].matches("^0+$")) {
		
        result += UNION_AND + "." + processor.getName(values[1]) + SCALE.getName(sign * values[1].length());
			
    
		}
    return result;
		

	}


}