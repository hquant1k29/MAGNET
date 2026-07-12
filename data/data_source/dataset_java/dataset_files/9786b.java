public class GPTCloneBench  {

public boolean equals (Object obj)  {
	
    if (obj instanceof Connection && 
           this.dstAddr.equals(((Connection) obj).dstAddr) && 
           this.dstPort == ((Connection) obj).dstPort && 
           this.protocol.equals(((Connection) obj).protocol) &&
           this.srcAddr.equals(((Connection) obj).srcAddr) &&
           this.srcPort == ((Connection) obj).srcPort)  {
		                    
        return true;
			
    
		}
    return false;
		

	}


}