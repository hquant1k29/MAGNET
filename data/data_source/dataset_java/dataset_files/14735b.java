public class GPTCloneBench  {

@Override
public boolean equals(Object obj)  {
	
    if (obj instanceof Connection)  {
		
        Connection other = (Connection) obj;
			
        return this == other || (dstAddr.equals(other.dstAddr) && dstPort == other.dstPort
                && protocol.equals(other.protocol) && srcAddr.equals(other.srcAddr)
                && srcPort == other.srcPort);
			
    
		}
    return false;
		

	}


}