public class GPTCloneBench  {

public static void main (String [] args) throws UnknownHostException, IOException  {
	
    InetAddress inet = InetAddress.getByAddress (new byte []  {
		127, 0, 0, 1
		});
		
    System.out.println ("Ping " + inet);
		
    System.out.println (inet.isReachable (5000) ? "Alive" : "Dead");
		
    inet = InetAddress.getByAddress (new byte []  {
		(byte) 216, (byte) 58, (byte) 212, (byte) 58
		});
		
    System.out.println ("Ping " + inet);
		
    System.out.println (inet.isReachable (5000) ? "Alive" : "Dead");
		

	} 


}