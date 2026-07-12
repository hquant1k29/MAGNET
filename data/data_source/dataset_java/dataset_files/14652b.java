public class GPTCloneBench  {

protected void exportDone(JComponent c, Transferable data, int action)  {
	
    if (indices != null && action == MOVE)  {
		
        removeItemsFromSource();
			
    
		}
    if (addCount > 0)  {
		
        adjustIndicesBasedOnAddCount();
			
    
		}
    resetIndicesAndCounts();
		

	}


}