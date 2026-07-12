public class GPTCloneBench  {

 private void expandAllNodes (JTree tree)  {
	
    int row = 0;
		
    while (row < tree.getRowCount())  {
		
        if (tree.isCollapsed(row))  {
			 //checks if row is collapsed
            tree.expandRow (row);
				
        
			}
        row++;
			
    
		}

	}


}