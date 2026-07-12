public class GPTCloneBench  {

	public static String readFileAsString(String fileName, String charsetName) throws IOException  {
	
	FileInputStream fis = new FileInputStream(fileName);
			try  {
		
		byte[] medBuffer = new byte[4096];
			
		int got;
			
		String fileContent = "";
					while ((got = fis.read(medBuffer)) != -1)  {
			
            fileContent += new String(medBuffer, 0, got);
				
        
			}		return charsetName != null ? new String(fileContent.getBytes(), charsetName) : fileContent;
				
		} finally  {
		
		fis.close();
			
	
		}

	}


}