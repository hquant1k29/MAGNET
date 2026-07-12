public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFSheet sheetOld, XSSFSheet sheetNew)  {
	
    adjustSheetProperties(sheetOld, sheetNew);
		
    adjustRows(workbookOld, workbookNew, sheetOld, sheetNew);
		
    adjustColumnProperties(sheetOld, sheetNew);
		
    adjustMergedRegions(sheetOld, sheetNew);
		

	}


}