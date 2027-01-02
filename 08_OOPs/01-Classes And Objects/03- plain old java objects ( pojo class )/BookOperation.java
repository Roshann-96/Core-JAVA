class Book 
{
	private String name;
	private String author;
	private int price;
	private int pages;
	
	public void setName(String name )
	{
		this.name = name;
	}
	public String getName()
	{
		return name;
	}
	public void setAuthor(String author )
	{
		this.author = author;
	}
	public String getAuthor()
	{
		return author;
	}
	public void setPrice(int price )
	{
		this.price = price;
	}
	public int getPrice()
	{
		return price;
	}
	public void setPages(int pages)
	{
		this.pages = pages;
	}
	public int getPages()
	{
		return pages;
	}
	
}
class bookDemo
{
	private Book details;
	
	void setBookDetails(Book details )
	{
		this.details = details;
	}
	void displayBookDetails()
	{
		String Name = details.getName();
		String Author = details.getAuthor();
		int Price = details.getPrice();
		int Pages = details.getPages();
		
		System.out.printf(" bookName : %s\n Author : %s\n Price : %d\n Pages : %d",Name,Author,Price,Pages );
	}
}
public class BookOperation
{
	public static void main(String x[])
	{
		bookDemo b1 = new bookDemo();
		Book b2 = new Book();
		
		b2.setName("Java Programming");
		b2.setAuthor("James Gosling");
		b2.setPrice(500);
		b2.setPages(350);
		
		b1.setBookDetails(b2);
		b1.displayBookDetails();
	}
	
}
