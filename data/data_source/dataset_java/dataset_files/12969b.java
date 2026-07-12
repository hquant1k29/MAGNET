public class GPTCloneBench  {

boolean isBinaryFile(File f) throws IOException  {
	
    String type = Files.probeContentType(f.toPath());
		
    return (type == null || !type.substring(0, 4).equalsIgnoreCase("text"));
		

	}


}