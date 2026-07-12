public class GPTCloneBench  {

 public static int getHours()  {
	
    int hours = 0;
		
    while (hours == 0)  {
		
        try  {
			
            System.out.println ("Here");
				
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
				
            hours = Integer.parseInt(br.readLine());
				        
			} catch (Exception e) {
			
            System.out.println(", please re-enter the hours again:");
				
            e.printStackTrace();
				
        
			}
    
		}
    System.out.println ("**hours input accepted**");
		
    return hours;
		

	}


}