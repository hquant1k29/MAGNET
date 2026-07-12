public class GPTCloneBench  {

 public static int getHours()  {
	
    int hours = 0;
		
    boolean hoursNotOk = true;
		
    while (hoursNotOk)  {
		
        try  {
			
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
				
            System.out.println("Here");
				
            hours = Integer.parseInt(br.readLine());
				
            hoursNotOk = false;
				
        
			} catch (IOException e)  {
			
            e.printStackTrace();
				
            System.out.println(", please re-enter the hours again:");
				
        
			}
    
		}
    System.out.println("**hours input accepted**");
		
    return hours;
		

	}


}