public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFSheet sheetOld, XSSFSheet sheetNew)  {
	
    updateSheetProperties(sheetOld, sheetNew);
		
    updateRows(workbookOld, workbookNew, sheetOld, sheetNew);
		
    updateColumnProperties(sheetOld, sheetNew);
		
    updateMergedRegions(sheetOld, sheetNew);
		

	}


}