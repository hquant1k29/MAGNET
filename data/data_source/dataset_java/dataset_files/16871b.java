public class GPTCloneBench  {

private void expandAllNodes(JTree tree)  {
	
    int i = tree.getRowCount();
		
    while(i-- > 0)  {
		
        tree.expandRow(i);
			
    
		}

	}


}