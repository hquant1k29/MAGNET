public class GPTCloneBench  {

 public boolean equals (Object obj)  {
	
    if (this == obj)  {
		
		return true;
			
	
		}
	if (obj == null)  {
		
		return false;
			
	
		}
	if (this.getClass() != obj.getClass())  {
		
		return false;
			
	
		}
	Connection other = (Connection) obj;
		
	if (this.dstAddr == null)  {
		
		if (other.dstAddr != null)  {
			
			return false;
				
		
			}
	
		} else if (! this.dstAddr.equals(other.dstAddr))  {
		
		return false;
			
	
		}
	if (this.dstPort != other.dstPort)  {
		
		return false;
			
	
		}
	if (this.protocol == null)  {
		
		if (other.protocol != null)  {
			
			return false;
				
		
			}
	
		} else if (! this.protocol.equals(other.protocol))  {
		
		return false;
			
	
		}
	if (this.srcAddr == null)  {
		
		if (other.srcAddr != null)  {
			
			return false;
				
		
			}
	
		} else if (! this.srcAddr.equals(other.srcAddr))  {
		
		return false;
			
	
		}
	if (this.srcPort != other.srcPort)  {
		
		return false;
			
	
		}
	return true;
		

	}


}