public class GPTCloneBench  {

 public String getName(String value) {
	
    String[] values = value.split(".");
		
    String name = processor.getName(values[0]);
		
    if(name.toString().equals(""))
        name = ZERO_TOKEN;
		
    if(!value.split(".")[1].equals("0")) {
		
        name = name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat((processor.getName(value.split(".")[1]))).concat(SEPARATOR).concat(SCALE.getName(Integer.parseInt("-".concat(value.split(".")[1].length()))));
			
    
		}
    else if(value.startsWith("-"))
        name = MINUS.concat(SEPARATOR).concat(name);
		
    return name;
		

	}


}