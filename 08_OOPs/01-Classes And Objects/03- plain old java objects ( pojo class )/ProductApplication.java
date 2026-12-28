class Product
{
	private String name;
	private int id;
	private int price;
	private String comp;
	
	public void setName( String name )
	{
		this.name = name;
	}
	public String getName()
	{
		return name;
	}
	public void setId( int id )
	{
		this.id = id;
	}
	public int getId()
	{
		return id;
	}
	public void setPrice( int price )
	{
		this.price = price;
	}
	public int getPrice()
	{
		return price;
	}
	public void setComp( String comp )
	{
		this.comp = comp;
	}
	public String getComp()
	{
		return comp;
	}
}
class Shop
{
	private Product prod;
	void addNewProduct( Product prod )
	{
		this.prod = prod;
	}
	void shopProduct()
	{
		String Name = prod.getName();
		int Id = prod.getId();
		int Price = prod.getPrice();
		String Comp = prod.getComp();
		
		System.out.println("Product Name = " +Name+ "\nProduct Id = " +Id+ "\nProduct Price = " +Price+ " rs"+ "\nProduct Company = " +Comp );
	}
}
public class ProductApplication
{
	public static void main(String x[] )
	{
		Shop s = new Shop();
		Product p = new Product();
		
		p.setName("Mobile");
		p.setId( 96 );
		p.setPrice( 46000 );
		p.setComp( "Samsung Galaxy" );
		
		s.addNewProduct( p );
		s.shopProduct();
	}
}