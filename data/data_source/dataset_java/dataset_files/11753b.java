public class GPTCloneBench  {

public static void main(String[] args)  {
	
    byte[] dataToCompress = "This is the test data.".getBytes(StandardCharsets.ISO_8859_1);
		
    try (OutputStream os = new FileOutputStream("zip_file.gz");
		 DataOutputStream dos = new DataOutputStream(new GZIPOutputStream(os)))  {
		
        dos.write(dataToCompress);
			
    
		} catch (Exception e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}