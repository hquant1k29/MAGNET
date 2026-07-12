public class GPTCloneBench  {

 public boolean isAvailable (String urlString, int timeout)  {
	
    try  {
		
        URL url = new URL (urlString);
			
        HttpURLConnection connection = (HttpURLConnection) url.openConnection ();
			
        connection.setRequestProperty ("Connection", "close");
			
        connection.setConnectTimeout (timeout);
			
        connection.connect ();
			
        int statusCode = connection.getResponseCode ();
			
        if (statusCode == 200)  {
			
            return true;
				
        
			} else return false;
			
    
		} catch (IOException e) {
		
        e.printStackTrace();
			
        return false;
			
    
		}

	}


}