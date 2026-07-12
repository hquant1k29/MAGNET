public class GPTCloneBench  {

public static void main(String[] args)  {
	
   Path path = Paths.get("zip_file.gz");
		
   String testString = "This is the test data.";
		
   try (OutputStream writer = new GZIPOutputStream(Files.newOutputStream(path)))  {
		
       writer.write(testString.getBytes());
			
   
		} catch (IOException ex)  {
		
       ex.printStackTrace();
			
   
		}

	}


}