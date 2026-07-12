public class GPTCloneBench  {

protected void exportDone(JComponent c, Transferable data, int action)  {
	
    if (action == MOVE && indices != null)  {
		
        removeIndicesFromModel();
			
    
		}
    if (addCount > 0)  {
		
        incrementIndices();
			
    
		}
    resetVariables();
		

	}


}