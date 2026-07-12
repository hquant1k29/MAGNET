public class GPTCloneBench  {

private void migrateRow(HSSFRow existingRow, XSSFRow newRow)  {
	
    XSSFCell newCell;
		
    newRow.setHeight(existingRow.getHeight());
		
    if (existingRow.getRowStyle() != null)  {
		
        Integer key = existingRow.getRowStyle().hashCode();
			
        if (!styleHash.containsKey(key)) this.migrateRow(key, existingRow.getRowStyle(), this.updatedWorkbook.createCellStyle ());
			
        newRow.setRowStyle(this.styleHash.get(key));
			
    
		}
    existingRow.forEach(cell ->  {
		
        newCell = newRow.createCell(cell.getColumnIndex(), cell.getCellType());
			
this.migrateRow((HSSFCell) cell, newCell);
			
    
		});
		
    this.endColumn = Math.max(this.endColumn, existingRow.getLastCellNum ());
		

	}


}