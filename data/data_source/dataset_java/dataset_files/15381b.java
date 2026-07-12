public class GPTCloneBench  {

public void show (String columnName)  {
	
    if(hiddenColumns.containsKey(columnName)) {
		
        tcm.addColumn ((TableColumn) hiddenColumns.get (columnName));
			
        int column = ((Integer) hiddenColumns.remove (":" + columnName)).intValue ();
			
        tcm.moveColumn (tcm.getColumnCount () - (tcm.getColumnCount () <= column ? 0 : 1), column);
			
        hiddenColumns.remove (columnName);
			
    
		}

	}


}