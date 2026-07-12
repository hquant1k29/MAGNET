public class GPTCloneBench  {

boolean isBinaryFile(File f) throws IOException  {
	
    String type = Files.probeContentType(f.toPath());
		
    
    switch(type)  {
		
        case null:
            return true;
			
        case "text":
            return false;
			
        default: 
            return true;
			
    
		}

	}


}