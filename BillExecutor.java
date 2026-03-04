class BillExecutor{

	public static void main(String[] args){
	
	
	Bill bill = new Bill();
	bill.billId = 1;
	int billId = bill.billId;
	bill.billAmount = 534.99;
	double billAmount = bill.billAmount;
	bill.isFinalBill = true;
	boolean isFinalBill = bill.isFinalBill;
	bill.isLatestBill = true;
	boolean isLatestBill = bill.isLatestBill;
	bill.billIssueDate = "03-02-2025";
	String billIssueDate = bill.billIssueDate;
	bill.billDueDate = "12-02-2025";
	String billDueDate = bill.billDueDate;
	bill.isBillOver = false;
	boolean isBillOver = bill.isBillOver;
	bill.billInvoiceNo ="A123";
	String billInvoiceNo = bill.billInvoiceNo;
	
	    System.out.println("the bill id is :" + billId);
		System.out.println("the bill amount is :" + billAmount );
		System.out.println("is the final is :" + isFinalBill);
		System.out.println("is the latest date is :" + isLatestBill);
		System.out.println("the bill issued date is :" + billIssueDate);
		System.out.println("the bill due date is :" + billDueDate);
		System.out.println("the bill invoice no is :" + billInvoiceNo);
	    System.out.println("current bill");
	}
}