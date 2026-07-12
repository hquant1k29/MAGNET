public class GPTCloneBench  {

private void expandAllNodes(JTree tree)  {
	
    int i = 0;
		
    int j = tree.getRowCount ();
		
    while (i < j)  {
		
        if(tree.isCollapsed(i) ) {
			
            tree.expandRow (i);
				
        
			}
        i++;
			
    
		}

	}


}