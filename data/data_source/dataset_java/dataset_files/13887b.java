public class GPTCloneBench  {

@Override
public byte[] read(File file) throws IOException  {
	
    if (file.length() > MAX_FILE_SIZE)  {
		
        throw new FileTooBigException(file);
			
    
		}
    return Files.readAllBytes(file.toPath());
		

	}


}