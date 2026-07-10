public class BookList{
	private Book books[];
	public BookList(){
		books = new Book[2];
	}
	public BookList(int size){
		books = new Book[size];
	}
	public void Insert (Book b){
		boolean flag = false;
		for (int i=0 ; i<books.length; i++){
			if(books[i]==null){
				books [i]= b;
				flag = true;
				break;
			}
		}
		if (flag){
			System.out.println("Book inserted successfully.");
		}
		else{
			System.out.println("Book insertion failed!!");
		}
	}
	
	public Book getByName(String bookName){
		Book b=null;
		for(int i=0; i<books.length ; i++){
			if(books[i]!= null){
				if (books[i].getBookName().equals(bookName)){
					b=books[i];
					break;
				}
			}
		}
		return b;
		
	}
		public Book getById(String bookId){
		Book b = null;
		for(int i=0;i<books.length;i++){
			if(books[i]!=null){
				if(books[i].getBookId().equals(bookId)){
					b = books[i];
					break;
				}
			}
		}
		return b;
	}
	public void Remove(String bookName){
		boolean flag = false;
		for (int i=0 ; i<books.length; i++){
			if(books[i]!=null){
				if(books[i].getBookName().equals(bookName)){
				books [i]= null;
				flag = true;
				break;
			    }
		    }
		}
		if(flag){
			System.out.println("Book remove successfully.");
		}
		else{
			System.out.println("No book name found");
		}
		
	}
	public void showAll(){
		for(int i=0; i<books.length; i++){
			if (books[i]!=null){
				books[i].showDetails();
			}
		}
	}
}