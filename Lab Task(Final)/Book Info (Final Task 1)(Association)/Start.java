import java.util.Scanner;

public class Start {
	public static void main (String [] args ){
		
		Scanner scNum = new Scanner(System.in);
		Scanner scStr = new Scanner(System.in);
	
	
	BookList books= new BookList(100);
	System.out.println("=== Welcome to Library Management System ===");
	while (true){
		    System.out.println("1.Show available books ");

	    	System.out.println("2. Insert a new Book");
			System.out.println("3. Show a Book ");
			System.out.println("4. Delete a book");
			System.out.println("5.Search a book by name");
			System.out.println("0. Exit");
			
			System.out.print("Enter Option Number:");
			int option = scNum.nextInt();
			
			if(option==0){
				break;
				}
				else if(option==1){
					
					books.showAll();
				}
			else if(option == 2){
				
			Book b = new Book ();
            System.out.print("Enter book name: ");
         	b.setBookName(scStr.nextLine());
        	System.out.print("Enter book author name: ");
	        b.setBookAuthor(scStr.nextLine());
	        System.out.print("Enter book id: ");
         	b.setBookId(scStr.nextLine());
        	System.out.print("Enter book type: ");
        	b.setBookType(scStr.nextLine());
        	System.out.print("Enter book copy: ");
        	b.setBookCopy(scNum.nextInt());
        	System.out.print("Enter number of adding book: ");
	        b.addBookCopy(scNum.nextInt());
	        books.Insert(b);
		    }
			
			else if(option==3){
				System.out.print("Enter book ID to show: ");
					String bookId = scStr.nextLine();
					Book tempb = books.getById(bookId);
					if(tempb!=null){
						tempb.showDetails();
					}
					else{
						System.out.println("No Book Found with this ID");
					}
			}
            
			else if(option == 4){
				System.out.print("Enter book name to remove: ");
			
				String bookName=scStr.nextLine();
				

				books.Remove(bookName);
			}
	        else if (option==5){
				System.out.print("Enter book name to search: ");
                String bookName=scStr.nextLine();	
				Book tempb = books.getByName(bookName);

             
				if(tempb!=null){
					tempb.showDetails();
				}
				else{
					System.out.println("No book found by this name.");
				}
			}
			else{
				System.out.println("Invalid option!");
			}
			
	
	    }
	}	
}



