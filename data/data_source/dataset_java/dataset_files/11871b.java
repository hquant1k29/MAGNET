public class GPTCloneBench  {

 private void expandAllNodes (JTree tree)  {
	
    int row = 0;
		
    while (row < tree.getRowCount())  {
		
        tree.expandPath(tree.getPathForRow(row + 1));
			 
        row++;
			
    
		}

	}


}