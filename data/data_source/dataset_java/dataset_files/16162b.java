public class GPTCloneBench  {

private void transform(HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFRow rowOld, XSSFRow rowNew)  {
	
    rowNew.setHeight(rowOld.getHeight());
		
    rowOld.cellIterator().forEachRemaining(cell ->  {
		
        XSSFCell newCell = rowNew.createCell(cell.getColumnIndex());
			
        newCell.setCellType(cell.getCellType());
			
        this.transform(workbookOld, workbookNew, (HSSFCell) cell, newCell);
			
    
		});
		
    this.lastColumn = Math.max(this.lastColumn, rowOld.getLastCellNum());
		

	}


}