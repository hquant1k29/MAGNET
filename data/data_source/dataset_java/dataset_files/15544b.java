public class GPTCloneBench  {

public static String readFileAsString(String fileName, String charsetName) throws java.io.IOException  {
	
    java.io.FileReader fileReader = new java.io.FileReader(fileName);
		
    char[] buffer = new char[1024];
		
    StringBuilder builder = new StringBuilder();
		
    int count;
		
    while((count = fileReader.read(buffer)) != -1)  {
		
        builder.append(new String(buffer, 0, count));
			
    
		}
    fileReader.close();
		
    return new String(builder.toString().getBytes(), charsetName);
		

	}


}