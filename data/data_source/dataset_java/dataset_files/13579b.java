public class GPTCloneBench  {

private void expandAllNodes(JTree tree)  {
	
    int rows = tree.getRowCount();
		
    for(int i = 0;
		 i < rows;
		 i++)  {
		
        tree.expandRow(i);
			
    
		}

	}


}