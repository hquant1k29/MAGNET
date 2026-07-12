public class GPTCloneBench  {

 public String getName (String value)  {
	
   boolean negative = value.startsWith ("-");
		    String[] parts = value.split("\\.");
		
    String intact = parts[0].replace("-", "");
		
    String name = processor.getName(intact);
		
    name = negative && !name.isEmpty() ? MINUS.concat (SEPARATOR).concat (name) : name;
		    if (parts.length > 1 && !parts[1].equals(""))  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(parts[1]) + SEPARATOR + SCALE.getName(-parts[1].length());
			
    
		}
    return name;
		

	}


}