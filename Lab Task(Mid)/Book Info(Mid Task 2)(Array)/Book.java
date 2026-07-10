public class Book {
	
	private String bookName;
	private String bookAuthor;
	private String bookId;
	private String bookType;
	private int bookCopy;
	private static int uniqueBookCounter;
	
	public Book (){
		
		System.out.println("E-Constructor");
		uniqueBookCounter++;
		
	}
	
	public Book(String bookName,String bookAuthor,String bookId,String bookType,int bookCopy){
		
		System.out.println("P-Constuctor");
		setBookName(bookName);
		setBookAuthor(bookAuthor);
		setBookId(bookId);
		setBookType(bookType);
		setBookCopy(bookCopy);
		uniqueBookCounter++;
	}
	
	public void setBookName (String bookName){
		
		this.bookName = bookName;
	}
	public String getBookName(){
		return bookName;
	}
	public void setBookAuthor (String bookAuthor){
		
		this.bookAuthor = bookAuthor;
	}
	public String getBookAuthor(){
		return bookAuthor;
	}
	public void setBookId (String bookId){
		
		this.bookId = bookId;
	}
	public String getBookId(){
		return bookId;
	}
	public void setBookType (String bookType){
		
		this.bookType = bookType;
	}
	public String getBookType(){
		return bookType;
	}
	public void setBookCopy (int bookCopy){
		
			
			this.bookCopy = bookCopy;
		}
	public int getBookCopy (){
		
		return bookCopy;
	}
	public void addBookCopy(int x){
		bookCopy=bookCopy+x;
		System.out.println("Total book number: "+ bookCopy);
	}
		
	
	public void showDetails(){
		
		System.out.println("************");
		System.out.println("bookName= " +bookName );
		System.out.println("bookId= " +bookId );
		System.out.println("bookAuthor= " +bookAuthor );
		System.out.println("bookType= " +bookType );
		System.out.println("bookCopy= " +bookCopy );
		System.out.println("************");
		System.out.println("Total Number of Unique Books: " + uniqueBookCounter);
	}
	
}