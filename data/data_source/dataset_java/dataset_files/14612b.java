public class GPTCloneBench  {

public static String readFileAsString(String fileName, String charsetName) throws java.io.IOException  {
	
    java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(fileName));
		
    StringBuilder stringBuilder = new StringBuilder();
		
    String line = null;
		
    while ((line = reader.readLine()) != null)  {
		
        stringBuilder.append(line + "\n");
			
    
		}
    reader.close();
		
    return new String(stringBuilder.toString().getBytes(), charsetName);
		

	}


}