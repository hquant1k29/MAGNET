public class GPTCloneBench  {

boolean isBinaryFile(File f) throws IOException  {
	
    String type = Files.probeContentType(f.toPath());
		
    if (type == null)  {
		
        return true;
			
    
		}
    if (type.startsWith("text"))  {
		
        return false;
			
    
		}
    return true;
		

	}


}