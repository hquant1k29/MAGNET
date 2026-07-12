public class GPTCloneBench  {

 public static boolean isAvailable (String urlString, int timeout) throws MalformedURLException, IOException  {
	
    URL url = new URL (urlString);
		
    HttpURLConnection connection = (HttpURLConnection) url.openConnection ();
		
    connection.setRequestProperty ("Connection", "close");
		
    connection.setConnectTimeout (timeout);
		
    connection.connect ();
		
    int statusCode = connection.getResponseCode ();
		
    if (statusCode == 200)  {
		
        return true;
			
    
		} else return false;
		

	}


}