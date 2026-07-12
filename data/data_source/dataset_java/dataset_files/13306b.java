public class GPTCloneBench  {

public static void main(String[] args)  {
	
    byte[] dataToCompress = "This is the test data.".getBytes(StandardCharsets.ISO_8859_1);
		
    try  {
		
        FileOutputStream fos = new FileOutputStream(new File("zip_file.gz"));
			
        DeflaterOutputStream dos = new GZIPOutputStream(fos);
			
        dos.write(dataToCompress);
			
        dos.close();
			
        fos.close();
			
    
		} catch (IOException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}