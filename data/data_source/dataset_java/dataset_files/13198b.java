public class GPTCloneBench  {

protected void exportDone(JComponent c, Transferable data, int action)  {
	
    if (needsRemoval(action))  {
		
        removeIndicesFromSource();
			
    
		}
    if (isAdditionDetected())  {
		
        for (int i = 0;
			 i < indices.length;
			 i++)  {
			
            updateIndex(i);
				
        
			}
    
		}
    resetValues();
		

	}


}