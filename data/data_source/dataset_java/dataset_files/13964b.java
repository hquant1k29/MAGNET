public class GPTCloneBench  {

 @Override
public boolean equals(Object obj) 
 {
	
    if (this == obj)
        return true;
		
    if (obj == null || getClass() != obj.getClass())
        return false;
		
    Connection other = (Connection) obj;
		
    return dstPort == other.dstPort && srcPort == other.srcPort && Objects.equals(dstAddr, other.dstAddr) 
    && Objects.equals(protocol, other.protocol) && Objects.equals(srcAddr, other.srcAddr);
		

	}


}