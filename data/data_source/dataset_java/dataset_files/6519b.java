public class GPTCloneBench  {

public boolean isAvailable() throws IOException  {
	
    URL url = new URL("URL HERE");
		
    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		
    connection.setRequestProperty("Connection", "close");
		
    connection.setConnectTimeout(10000);
		
    connection.connect();
		
    return (connection.getResponseCode() == 200);
		

	}


}