public class GPTCloneBench  {

    public String inputStreamToString (InputStream inputStream) throws IOException  {
	
        StringBuilder result = new StringBuilder (UTF_8);
		
        BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));
		
        String line = "";
		
        boolean flag = false;
		
        while((line = br.readLine()) != null)  {
		
            if (flag) {
			
                result.append (System.getProperty ("line.separator"));
				
            
			}
            result.append (line);
			
            flag = true;
			
        
		}
        return result.toString();
		

	}


}