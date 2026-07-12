public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
 InetAddress inet = InetAddress.getByName("127.0.0.1");
		
 System.out.println ("Request to " + inet);
		
 System.out.println (inet.isReachable (5000) ? "Pass" : "Fail");
		
 inet = InetAddress.getByName ("173.194.32.38");
		
 System.out.println ("Request to " + inet);
		
 System.out.println (inet.isReachable (5000) ? "Pass" : "Fail");
		

	}


}