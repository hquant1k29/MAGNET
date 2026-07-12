public class GPTCloneBench  {

public boolean equals (Object obj)  {
	
    if (this == obj) return true;
		    Connection other;
		
    if (!(obj instanceof Connection)) return false;
		
    else  {
		
        other = (Connection) obj;
			
    
		}
    
    if (dstAddr.equals(other.dstAddr) 
            && dstPort==other.dstPort
            && protocol.equals(other.protocol)
            && srcAddr.equals(other.srcAddr)
            && srcPort==other.srcPort)  {
		
        return true;
			
    
		}
    return false;
		

	}


}