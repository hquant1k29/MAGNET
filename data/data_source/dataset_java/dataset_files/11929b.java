public class GPTCloneBench  {

   
private void expandAllNodes(JTree tree)  {
	
    new TreePath(tree.getPathForRow(tree.getRowCount()-1));
		
    for (int i = 0;
		 i < tree.getRowCount();
		 i++)  {
		
        tree.expandRow(i);
			
    
		}

	}


}