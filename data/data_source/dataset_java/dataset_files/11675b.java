public class GPTCloneBench  {

 private void expandAllNodes(JTree tree)  {
	
    int rows = 0;
		
    while (rows < tree.getRowCount())  {
		
        rows++;
			
        tree.expandRow(rows);
			
    
		}

	}


}