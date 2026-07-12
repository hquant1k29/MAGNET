public class GPTCloneBench  {

 protected void exportDone (JComponent c, Transferable data, int action)  {
	 if (action == MOVE && indices != null)  {
		
        DefaultListModel model = (DefaultListModel) source.getModel();
			
        for (int i : indices)  {
			
            model.removeElementAt(i);
				
        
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