public class GPTCloneBench  {

 
private void transform3()  {
	
    System.out.println("transform3 Workbook");
		
    XSSFSheet sheetNew;
		
    HSSFSheet sheetOld;
		
    workbookNew.setForceFormulaRecalculation(workbookOld.getForceFormulaRecalculation());
		
    workbookNew.setMissingCellPolicy(workbookOld.getMissingCellPolicy());
		
    for (int i = 0;
		 i < workbookOld.getNumberOfSheets();
		 i ++)  {
		
        sheetOld = workbookOld.getSheetAt(i);
			
        String sheetName = sheetOld.getSheetName();
			
        sheetNew = workbookNew.createSheet(sheetName);
			
        transform3(sheetOld, sheetNew);
			
    
		}

	}


}