public class GPTCloneBench  {

boolean isBinaryFile(File f) throws IOException  {
	
    return !(Files.probeContentType(f.toPath()).startsWith("text"));
		

	}


}