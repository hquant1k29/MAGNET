public class GPTCloneBench  {

public static void main(String[] args)  {
	
    byte[] dataToCompress = "This is the test data.".getBytes(StandardCharsets.UTF_8);
		
    try (FileOutputStream fileStream = new FileOutputStream ("zip_file.gz");
		
         ByteArrayOutputStream byteStream = new ByteArrayOutputStream(dataToCompress.length);
		
         GZIPOutputStream zipStream = new GZIPOutputStream(byteStream))  {
		
        zipStream.write(dataToCompress);
			
        fileStream.write(byteStream.toByteArray());
			
    
		} catch (IOException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}