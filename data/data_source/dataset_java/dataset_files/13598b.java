public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFSheet sheetOld, XSSFSheet sheetNew)  {
	
    copySheetProperties(sheetOld, sheetNew);
		
    copyRows(workbookOld, workbookNew, sheetOld, sheetNew);
		
    copyColumnProperties(sheetOld, sheetNew);
		
    copyMergedRegions(sheetOld, sheetNew);
		

	}


}