public class GPTCloneBench  {

public static void main(String[] args)  {
	
    byte[] dataToCompress = "This is the test data.".getBytes(StandardCharsets.ISO_8859_1);
		
    try  {
		
        GZIPOutputStream gzipOutput = new GZIPOutputStream(new FileOutputStream("zip_file.gz"));
			
        gzipOutput.write(dataToCompress);
			
        gzipOutput.close();
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}