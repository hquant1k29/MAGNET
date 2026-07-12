public class GPTCloneBench  {

protected void cleanup (JComponent c, boolean remove)  {
	
    if (remove && rows != null)  {
		
        var model = (DefaultTableModel) ((JTable) c).getModel();
			
        IntStream.rangeClosed(0, rows.length - 1).forEach(i -> model.removeRow(rows[i]));
			
    
		}
    rows = null;
		
    addCount = 0;
		
    addIndex = -1;
		

	}


}