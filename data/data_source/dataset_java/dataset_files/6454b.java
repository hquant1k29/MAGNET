public class GPTCloneBench  {

private void transform(HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFRow rowOld, XSSFRow rowNew)  {
	
    rowNew.setHeight(rowOld.getHeight());
		
    for (Cell cell : rowOld)  {
		
        XSSFCell newCell = rowNew.createCell(cell.getColumnIndex(), cell.getCellType());
			
        transform(workbookOld, workbookNew, (HSSFCell) cell, newCell);
			
    
		}
    this.lastColumn = Math.max(this.lastColumn, rowOld.getLastCellNum());
		

	}


}