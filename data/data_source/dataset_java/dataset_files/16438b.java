public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String testData = "This is the test data.";
		
    try (FileWriter fw = new FileWriter(new File("zip_file.txt"));
		
        BufferedWriter bw = new BufferedWriter(fw);
		
        GZIPOutputStream zipStream = new GZIPOutputStream(Files.newOutputStream(Paths.get("zip_file.gz"))))  {
		
        bw.write(testData);
			
        bw.flush();
			
        byte[] bytes = Files.readAllBytes(Paths.get("zip_file.txt"));
			
        zipStream.write(bytes, 0, bytes.length);
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace();
			
    
		}

	}


}