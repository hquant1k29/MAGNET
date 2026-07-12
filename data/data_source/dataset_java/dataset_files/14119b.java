public class GPTCloneBench  {

public static void main(String[] args)  {
	
    System.out.println("Generating 10 random integers in range 1..10.");
		
    Random random = new Random();
		
    for (int i = 0;
		 i < 10;
		 i++)  {
		
        System.out.println(1 + random.nextInt(10));
			
    
		}
    System.out.println("Done");
		

	}


}