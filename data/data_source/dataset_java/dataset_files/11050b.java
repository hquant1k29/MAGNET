public class GPTCloneBench  {

@Override
public boolean equals(Object obj)  {
	
    if (!(obj instanceof Connection))
        return false;
		
    
    Connection other = (Connection) obj;
		
    return this.dstAddr.equals(other.dstAddr) && this.dstPort == other.dstPort &&
            this.protocol.equals(other.protocol) && this.srcAddr.equals(other.srcAddr) &&
            this.srcPort == other.srcPort;
		

	}


}