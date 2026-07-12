public class GPTCloneBench  {

 public static void printTable(String[] countries, int[] populations)  {
	
    new Object()  {
		
        void print(int i)  {
			
            if (i < countries.length)  {
				
                System.out.println(countries[i] + ":" + populations[i]);
					
                print(i + 1);
					
            
				}
        
			}
    
		}.print(0);
		

	}


}