class BankOperation
{
	private String holdname;
	private int accnumb;
	private String bankname;
	private int balance;
	
	public void setHoldName(String holdname)
	{
		this.holdname = holdname;
	}
	public String getHoldName()
	{
		return holdname;
	}
	public void setAccNumb(int accnumb)
	{
		this.accnumb = accnumb;
	}
	public int getAccNumb()
	{
		return accnumb;
	}
	public void setBankName(String bankname)
	{
		this.bankname = bankname;
	}
	public String getBankName()
	{
		return bankname;
	}
	public void setBalance(int balance)
	{
		this.balance = balance;
	}
	public int getBalance()
	{
		return balance;
	}
}
class BankDemo
{
	private BankOperation bank;
	
	void addBank( BankOperation bank )
	{
		this.bank = bank;
	}
	void addBankDetails()
	{
		String HoldName = bank.getHoldName();
		int AccNumb = bank.getAccNumb();
		String BankName = bank.getBankName();
		int Balance = bank.getBalance();
		
		System.out.printf(" Account Holder Name = %s\n Account Number = %d\n Bank Name = %s\n Account Balance = %d",HoldName,AccNumb,BankName,Balance);
	}
}
public class BankAccount
{
	public static void main(String x[])
	{
		BankOperation b = new BankOperation();
		BankDemo d = new BankDemo();
		
		b.setHoldName("Rosh");
		b.setAccNumb(123456789);
		b.setBankName("SBI");
		b.setBalance(45000);
		
		d.addBank(b);
		d.addBankDetails();
	}
}
