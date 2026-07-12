public class GPTCloneBench  {

protected void cleanUp(JComponent component, boolean shouldRemove)  {
	
   JTable source = (JTable) component;
		
   if (shouldRemove && rows != null)  {
		
      DefaultTableModel model = (DefaultTableModel) source.getModel();
			
      removeRows(model);
			
   
		}
   resetRowsParams();
		

	}


}