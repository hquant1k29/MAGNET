public class GPTCloneBench  {

protected void exportDone(JComponent c, Transferable data, int action)  {
	
    if (isMoveAction(action))  {
		
        deleteModelElements();
			
    
		}
    if (hasAddCount())  {
		
        shiftIndicesPositions();
			
    
		}
    nullifyIndices();
		
    resetAddProperties();
		

	}


}