public class GPTCloneBench  {

protected void exportDone(JComponent c, Transferable data, int action)  {
	
    if (indices != null && isMoveAction(action))  {
		
        removeIndices();
			
    
		}
    if (addCount > 0)  {
		
        adjustIndices();
			
    
		}
    resetIndices();
		

	}


}