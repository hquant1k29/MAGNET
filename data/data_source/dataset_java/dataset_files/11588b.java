public class GPTCloneBench  {

 public boolean equals(Object obj)  {
	
    if (this == obj)
        return true;
		
        
    if (obj instanceof Connection)  {
		
        Connection other = (Connection) obj;
			
        if ((this.dstAddr != null && other.dstAddr != null &&  this.dstAddr.equals(other.dstAddr))
            || (this.dstAddr == null && other.dstAddr == null)) 
         {
			
            if (this.dstPort == other.dstPort)  {
				
                if (( this.protocol != null && other.protocol != null && this.protocol.equals(other.protocol))
                    || ( this.protocol == null && other.protocol == null)) 
                 {
					
                    if (( this.srcAddr != null && other.srcAddr != null && this.srcAddr.equals(other.srcAddr))
                        || ( this.srcAddr == null && other.srcAddr == null)) 
                     {
						
                        if (this.srcPort == other.srcPort)  {
							
                            return true;
								
                        
							}
                    
						}
                
					}
            
				}
        
			}
    
		}
    return false;
		

	}


}