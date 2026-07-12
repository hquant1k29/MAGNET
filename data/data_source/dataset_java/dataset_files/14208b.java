public class GPTCloneBench  {

boolean isBinaryFile(File f) throws IOException  {
	
    String type = Files.probeContentType(f.toPath());
		
    return (type != null && type.startsWith("text")) ? false : true;
		

	}


}