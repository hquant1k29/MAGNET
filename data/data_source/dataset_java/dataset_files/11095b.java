public class GPTCloneBench  {

public static void main(String[] args)  {
	
    byte[] dataToCompress = "This is the test data.".getBytes(StandardCharsets.ISO_8859_1);
		
    try  {
		
        OutputStream out = new GZIPOutputStream(new FileOutputStream("zip_file.gz"));
			
        out.write(dataToCompress);
			
        out.close();
			
    
		} catch (IOException err)  {
		
        err.printStackTrace();
			
    
		}

	}


}