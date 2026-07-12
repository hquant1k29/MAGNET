public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    JsonElement je = JsonParser.parseReader(new InputStreamReader(inputStream, "UTF-8"));
		
    String jsonString = je.toString();
		
    return jsonString;
		

	}


}