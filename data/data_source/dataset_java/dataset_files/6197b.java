public class GPTCloneBench  {

protected void cleanup(JComponent c, boolean remove)  {
	
    if(remove && rows != null)  {
		
        DefaultTableModel model = (DefaultTableModel) ((JTable) c).getModel();
			
        IntStream.iterate(rows.length - 1, i -> i - 1).limit(rows.length).forEach(i -> model.removeRow(i));
			
    
		}
    rows = null;
		
    addCount = 0;
		
    addIndex = -1;
		

	}


}