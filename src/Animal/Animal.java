package Animal;


public class Animal {

	String title;
	String author;
	
    // Constructor
    public Animal() {
        title 	= 	"Apple";
        author	=	"Steve Jobs";
    }

    public static void main(String[] args) {
		
		Animal bk = new Animal();
		System.out.println("Book Title:" + " " + bk.title);
		System.out.println("Author:" + " " + bk.author); 
		
	}
}






