public class GPTCloneBench  {

public static void main (String [] args) throws UnknownHostException, IOException  {
	
    InetAddress inet;
		
    byte [] address1 =  {
		127, 0, 0, 1
		};
    byte [] address2 =  {
		(byte) 173, (byte) 194, 32, 38
		};
    
    checkHostReachability(address1);
		
    checkHostReachability(address2);
		

	}


}