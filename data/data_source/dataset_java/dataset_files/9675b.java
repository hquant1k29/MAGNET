public class GPTCloneBench  {

private void transform(XSSFWorkbook workbookOld, HSSFWorkbook workbookNew, XSSFCell cellOld, HSSFCell cellNew)  {
	
    copyCellComment(cellOld, cellNew);
		
    Integer hash = cellOld.getCellStyle().hashCode();
		
    handleCellStyle(workbookOld, workbookNew, hash, cellOld.getCellStyle());
		
    handleCellValue(cellNew, cellOld);
		

	}


}