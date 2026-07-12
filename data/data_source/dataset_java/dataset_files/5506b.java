public class GPTCloneBench  {

protected void cleanUp(JComponent c, boolean remove)  {
	
   JTable source = (JTable) c;
		
   if (remove && rows != null)  {
		
      DefaultTableModel model = (DefaultTableModel) source.getModel();
			
      for (int i = rows.length - 1;
			 i >= 0;
			 i--)  {
			
          model.removeRow(rows[i]);
				
      
			}
   
		}
   rowsUpdate();
		

	}


}