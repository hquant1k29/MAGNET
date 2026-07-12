public class GPTCloneBench  {

public static void main (String [] args)  {
	
      Scanner scannerObj = new Scanner(System.in);
		
      int total = Integer.parseInt(scannerObj.nextLine ().trim());
		
      for (int count = 0;
		 count < total;
		 count++)  {
		
          double probability = processTry(scannerObj);
			
          System.out.println(probability);
			
      
		}
      scannerObj.close();
		

	}

}