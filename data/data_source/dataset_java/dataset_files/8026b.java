public class GPTCloneBench  {

 
public String deriveName(String val)  {
	
    StringBuilder strBuf = new StringBuilder();
		
    String start, end;
		
    if (val.length() < partDivide())  {
		
        start = "";
			
        end = val;
			
    
		} else  {
		
        int index = val.length() - partDivide();
			
        start = val.substring(0, index);
			
        end = val.substring(index);
			
    
		}
    String startName = highProc().getName(start);
		
    String endName = lowProc().getName(end);
		
    if (!startName.isEmpty())  {
		
        strBuf.append(startName).append(SEP).append(getToken());
			
        if (!endName.isEmpty())  {
			
            strBuf.append(SEP);
				
        
			}
    
		}
    if (!endName.isEmpty())  {
		
        strBuf.append(endName);
			
    
		}
    return strBuf.toString();
		

	}


}