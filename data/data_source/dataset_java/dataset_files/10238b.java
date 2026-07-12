public class GPTCloneBench  {

 private void expandAllNodes (JTree tree)  {
	
    for (int row = 0;
		 row < tree.getRowCount ();
		 row++)  {
		
        tree.expandRow (row);
			
    
		}

	}


}