public class GPTCloneBench  {

protected void exportDone(JComponent c, Transferable data, int action)  {
	
    if (indices != null && action == MOVE)  {
		
        removeObjectFromModel();
			
    
		}
    if (addCount > 0)  {
		
        FixIndicesPosition();
			
    
		}
    resetParameters();
		

	}


}