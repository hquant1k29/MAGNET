public class GPTCloneBench  {

protected void exportDone(JComponent c, Transferable data, int action)  {
	
    if (action == MOVE)  {
		
        deleteIndices();
			
    
		}
    if (addCount > 0)  {
		
        updateIndices();
			
    
		}
    clearIndices();
		
    resetAddIndexAndCount();
		

	}


}