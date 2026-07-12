public class GPTCloneBench  {

public static void main (String [] args)  {
	
    try  {
		
        InetAddress address = InetAddress.getByName("192.168.2.112");
			
        boolean reachability = address.isReachable (10000);
			
        System.out.println("Is host reachable? " + reachability);
			
    
		} catch (Exception ex)  {
		
        ex.printStackTrace();
			
    
		}

	}


}