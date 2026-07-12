public class GPTCloneBench  {

boolean isBinaryFile(File f) throws IOException  {
	
	String s = Files.probeContentType(f.toPath());
		
	if (s == null)  {
		
		return false;
			
	
		}
	if (!s.startsWith("text"))  {
		
		return true;
			
	
		} else  {
		
		return false;
			
	
		}

	}


}