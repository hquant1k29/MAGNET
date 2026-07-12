public class GPTCloneBench  {

 private void expandAllNodes (JTree tree)  {
	
    Stack<TreePath> stack = new Stack<>();
		
    stack.push(tree.getPathForRow(0));
		
 
    while (!stack.isEmpty())  {
		
        TreePath path = stack.pop();
			
        tree.expandPath(path);
			
        for (int row = 0;
			 row < tree.getRowCount (path);
			 row++)  {
			
            stack.push(tree.getPathForRow(row));
				
        
			}
    
		}

	}


}