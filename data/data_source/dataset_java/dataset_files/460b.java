public class GPTCloneBench  {

 public void run()  {
	 
    System.out.println("New Communication Thread Started");
		   
    try {
		
        PrintWriter writer = new PrintWriter(clientSocket.getOutputStream(), true);
			 
        BufferedReader reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
			
        String line = null;
			
        while((line = reader.readLine()) != null)  {
			 
            System.out.println("Received: "+ line);
				
            if(line.matches("\\d+"))  {
				
                long pauseValue = Long.valueOf(line);
					
                pause = pauseValue;
					 
                writer.println("OK, pausing for "+line+" ms");
					
            
				}
            if(line.equals("BYE"))  {
				
                writer.println("OK, bye!");
					 
                break;
					 
            
				} 
            if(line.equals("STOP"))  {
				 
                writer.println("OK, stopping!");
					 
                System.exit(1);
					
            
				} 
        
			} 
        writer.close();
			 
        reader.close();
			 
        clientSocket.close();
			 
    
		} catch(IOException e)  {
		 
        System.err.println("Problem with Communication Server");
			 
        System.exit(1);
			 
    
		}

	} 


}