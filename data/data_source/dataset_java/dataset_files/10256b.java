public class GPTCloneBench  {

public static void main(String[] args)  {
	
    byte[] dataToCompress = "This is the test data.".getBytes(StandardCharsets.ISO_8859_1);
		
    try  {
		
        Files.write(Paths.get("zip_file.gz"), dataToCompress, StandardOpenOption.CREATE);
			
    
		} catch (IOException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}