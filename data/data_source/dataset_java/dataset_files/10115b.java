public class GPTCloneBench  {

public String extractName (String value)  {
	
    boolean negative = false;
		
    if (value.startsWith ("-"))  {
		
        negative = true;
			
        value = value.substring (1);
			
    
		}
    String[] parts = value.split("\\.");
		
    String name = processor.getName (parts[0]);
		
    if (negative)  {
		
        name = MINUS.concat (SEPARATOR).concat (name);
			
    
		}
    if (parts.length > 1 && !parts[1].isEmpty())  {
		
        name = name.concat (SEPARATOR).concat (processor.getName (parts[1]) );
			
    
		}
    return name;
		

	}


}