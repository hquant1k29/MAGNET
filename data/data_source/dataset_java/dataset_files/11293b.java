public class GPTCloneBench  {

protected synchronized void cleanup(JComponent c, boolean remove)  {
	
    if(remove && rows != null)  {
		
        DefaultTableModel model = (DefaultTableModel) ((JTable) c).getModel();
			
        Arrays.stream(rows).forEach(i -> model.removeRow(i));
			
    
		}
    rows = null;
		
    addCount = 0;
		
    addIndex = -1;
		

	}


}