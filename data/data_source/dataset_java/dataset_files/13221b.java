public class GPTCloneBench  {

public static void main (String [] args)  {
	
    ThreadLocalRandom ran = ThreadLocalRandom.current();
		
    int min, max;
		
    BufferedReader input = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("Enter min range:");
		
    try  {
		
        min = Integer.parseInt(input.readLine ());
			
        System.out.println ("Enter max range:");
			
        max = Integer.parseInt(input.readLine ());
			
        int num = ran.nextInt (min);
			
        int num1 = ran.nextInt (max);
			
        System.out.println ("Random Number between given range is " + num1);
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}