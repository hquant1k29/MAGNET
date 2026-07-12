public class GPTCloneBench  {

 public boolean equals (Object obj)  {
	
    if (this == obj) 
        return true;
		
    if (obj == null || this.getClass() != obj.getClass()) 
        return false;
		
    Connection other = (Connection) obj;
		
    if (((this.dstAddr == null && other.dstAddr != null) ||
        (this.dstAddr != null && ! this.dstAddr.equals(other.dstAddr))) ||
        this.dstPort != other.dstPort ||
        ((this.protocol == null && other.protocol != null) ||
        (this.protocol != null && ! this.protocol.equals(other.protocol))) ||
        ((this.srcAddr == null && other.srcAddr != null) ||
        (this.srcAddr != null && ! this.srcAddr.equals(other.srcAddr))) ||
        this.srcPort != other.srcPort)
        return false;
		
    else return true;
		

	}


}