public class GPTCloneBench  {

protected void cleanup (JComponent c, boolean remove)  {
	
    if (remove && rows != null)  {
		
        var model = (DefaultTableModel) ((JTable) c).getModel();
			
        IntStream.range(0, rows.length).forEach(i -> model.removeRow(rows[i]));
			
    
		}
    rows = null;
		
    addCount = 0;
		
    addIndex = -1;
		

	}


}