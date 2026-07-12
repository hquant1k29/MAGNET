public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFSheet sheetOld, XSSFSheet sheetNew)  {
	
    transferSheetProperties(sheetOld, sheetNew);
		
    transferRows(workbookOld, workbookNew, sheetOld, sheetNew);
		
    transferColumnProperties(sheetOld, sheetNew);
		
    transferMergedRegions(sheetOld, sheetNew);
		

	}


}