public class GPTCloneBench  {

    private byte [] readData(String filename, int startByte, int chunkSize) throws Exception  {
	
    Path path = Paths.get(filename);
		
    byte[] bytes = Files.readAllBytes(path);
		 
    if (startByte+chunkSize<=bytes.length) 
        return Arrays.copyOfRange(bytes, startByte, startByte+chunkSize);
		 
    else
        return Arrays.copyOfRange(bytes, startByte, bytes.length);
		

	}


}