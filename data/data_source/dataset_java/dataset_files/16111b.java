public class GPTCloneBench  {

public static int countLines(File input) throws IOException  {
	
    FileInputStream fileStream = new FileInputStream(input);
		
    byte[] bytes = new byte[(int)input.length()];
		
    fileStream.read(bytes);
		
    String text = new String(bytes);
		
    String[] lines = text.split("\r\n|\r|\n");
		
    fileStream.close();
		
    return lines.length;
		

	}


}