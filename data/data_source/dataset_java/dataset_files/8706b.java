public class GPTCloneBench  {

 public ResponseEntity<?> match(@PathVariable String matchId,@RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
        try  {
		
            Product p = service.getProduct(request.getProductId());
			
            if (p != null) 
                return new ResponseEntity<Product>(p, HttpStatus.OK);
			
        
		} catch (Exception ex)  {
		
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
			
        
		}
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		

	}


}