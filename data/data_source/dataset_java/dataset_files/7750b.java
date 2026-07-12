public class GPTCloneBench  {

private void modifyRow(HSSFRow originalRow, XSSFRow newRow)  {
	
    XSSFCell tempCell;
		
    newRow.setHeight(originalRow.getHeight());
		
    if (originalRow.getRowStyle() != null)  {
		
        Integer hash = originalRow.getRowStyle().hashCode();
			
        if (!this.styleRecord.containsKey(hash))
            this.modifyRow(hash, originalRow.getRowStyle(), this.newWorkbook.createCellStyle());
			
        newRow.setRowStyle(this.styleRecord.get(hash));
			
    
		}
    originalRow.forEach(cell ->  {
		
        tempCell = newRow.createCell(cell.getColumnIndex(), cell.getCellType());
			
        this.modifyRow((HSSFCell) cell, tempCell);
			
    
		});
		
    this.highestColumn = Math.max(this.highestColumn, originalRow.getLastCellNum ());
		

	}


}