public class GPTCloneBench  {

 protected void exportDone (JComponent c, Transferable data, int action)  {
	if (action == MOVE && indices != null)  {
		
        DefaultListModel model = (DefaultListModel) source.getModel();
			
        for (int i = indices.length - 1;
			 i >= 0;
			 i--)  {
			
            model.remove(indices[i]);
				
        
			}
    
		}
    if (addCount > 0)  {
		
        for (int i : indices)  {
			
            if (i > addIndex)  {
				
                indices[i] += addCount;
					
            
				}
        
			}
    
		}
    indices = null;
		
    addIndex = -1;
		
    addCount = 0;
		

	}


}