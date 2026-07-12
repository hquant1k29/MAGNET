public class GPTCloneBench  {

boolean isBinaryFile(File f) throws IOException  {
	
    String type = Files.probeContentType(f.toPath());
		
    
    if (type == null || !type.startsWith("text"))  {
		
        return true;
			
    
		} else  {
		
        return false;
			
    
		}

	}


}