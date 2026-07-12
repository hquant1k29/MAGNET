public class GPTCloneBench  {

 public void run()  {
	 
    System.out.println("New Communication Thread Started");
		   
    try  {
		
        PrintWriter writer = new PrintWriter(clientSocket.getOutputStream(), true);
			 
        BufferedReader reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
			
        String line;
			
        while((line = reader.readLine()) != null)  {
			 
            System.out.println("Received: "+ line);
				
            if (line.matches("\\d+"))  {
				
                long pauseInput = Long.parseLong(line);
					
                pause = pauseInput;
					
                writer.println("OK, pausing for " + line + " ms");
					
            
				}
            if (line.equals("BYE"))  {
				
                writer.println("OK, bye!");
					
                break;
					
            
				}
            if (line.equals("STOP"))  {
				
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