public class GPTCloneBench  {

boolean isBinaryFile(File f) throws IOException  {
	
    return !Optional.ofNullable(Files.probeContentType(f.toPath())).map(s -> s.startsWith("text")).orElse(false);
		

	}


}