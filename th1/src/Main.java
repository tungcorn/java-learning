//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Author anAuthor = new Author("J.K. Rowling", "chibu@gmail.com", 'F');
        System.out.println(anAuthor.toString()); // Author's toString()
        Book aBook = new Book("Harry Potter", anAuthor, 29.99, 100);

    }
}