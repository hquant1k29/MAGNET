public class GPTCloneBench  {

public static void main (String [] args)  {
	
    try  {
		
        InetAddress addr = InetAddress.getByName("192.168.1.200");
			
        boolean reachable = addr.isReachable(10000);
			
        System.out.println("Is host reachable? " + reachable);
			
    
		} catch (Exception e)  {
		
        e.printStackTrace();
			
    
		}

	}


}