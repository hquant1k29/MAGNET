public class GPTCloneBench  {

 public void processRow(ResultSet rs) throws SQLException  {
	
    Long id = rs.getLong("CUSTOMER_ID");
		
    Customer customer = map.get(id);
		
    if(Objects.nonNull(customer))  {
		
        List ordersList = Optional.ofNullable(customer.getOrders()).orElseGet(ArrayList::new);
			
        Order order = new Order();
			
        order.setId(rs.getLong("ORDER_ID"));
			
        ordersList.add(order);
			
        customer.setOrders(ordersList);
			
    
		}

	}


}