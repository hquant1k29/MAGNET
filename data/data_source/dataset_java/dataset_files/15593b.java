public class GPTCloneBench  {

private void expandAllNodes(JTree tree)  {
	
    if (tree != null)  {
		
        for(int i = 0;
			 i < tree.getRowCount();
			 i++)  {
			
            tree.expandRow(i);
				
        
			}
    
		}

	}


}