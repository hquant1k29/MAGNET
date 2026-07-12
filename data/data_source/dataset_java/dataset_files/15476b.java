public class GPTCloneBench  {

boolean isBinaryFile(File f) throws IOException  {
	
    String type = Files.probeContentType(f.toPath());
		
    boolean isText = type != null && type.startsWith("text");
		
    return !isText;
		

	}


}