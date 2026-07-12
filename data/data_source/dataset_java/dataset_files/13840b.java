public class GPTCloneBench  {

public static void main(String[] args)  {
	
    byte[] dataToCompress = "This is the test data.".getBytes(StandardCharsets.ISO_8859_1);
		
    File file = new File("zip_file.gz");
		
    try ( FileOutputStream fileStream = new FileOutputStream(file);
		
          ByteArrayOutputStream byteStream = new ByteArrayOutputStream (dataToCompress.length);
		
          GZIPOutputStream zipStream = new GZIPOutputStream (byteStream))  {
		
            zipStream.write (dataToCompress);
			
            byte [] compressedData = byteStream.toByteArray ();
			
            fileStream.write (compressedData);
			
    
		} catch (Exception e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}