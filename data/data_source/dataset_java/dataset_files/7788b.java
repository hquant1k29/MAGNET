public class GPTCloneBench  {

public static void main(String args[]) throws Exception  {
	
    InetAddress inet = InetAddress.getByAddress (new byte []  {
		127, 0, 0, 1
		});
		
    System.out.println ("Ping " + inet);
		
    System.out.println (inet.isReachable (5000) ? "OK" : "Fail");
		
    inet = InetAddress.getByAddress (new byte []  {
		(byte) 95, (byte) 142, 35, 109
		});
		
    System.out.println ("Ping " + inet);
		
    System.out.println (inet.isReachable (5000) ? "OK" : "Fail");
		

	} 


}