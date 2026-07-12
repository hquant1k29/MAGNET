public class GPTCloneBench  {

 public boolean isAvailable (String urlString)  {
	
    try  {
		
        URL url = new URL (urlString);
			
        HttpURLConnection connection = (HttpURLConnection) url.openConnection ();
			
        connection.setRequestProperty ("Connection", "close");
			
        connection.setConnectTimeout (10000);
			
        connection.connect ();
			
        int statusCode = connection.getResponseCode ();
			
        if (statusCode == 200 || statusCode == 404)  {
			
            return true;
				
        
			} else return false;
			
    
		} catch (IOException e) {
		
        e.printStackTrace();
			
        return false;
			
    
		}

	}


}