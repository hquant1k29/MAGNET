public class GPTCloneBench  {

@Override
public boolean equals(Object obj)  {
	
    if (this == obj) return true;
		
    
    if (obj instanceof Connection)  {
		
        Connection other = (Connection) obj;
			
        
        return Objects.equals(dstAddr, other.dstAddr) && Objects.equals(dstPort, other.dstPort)
                && Objects.equals(protocol, other.protocol) && Objects.equals(srcAddr, other.srcAddr)
                && Objects.equals(srcPort, other.srcPort);
			
    
		}
    return false;
		

	}


}