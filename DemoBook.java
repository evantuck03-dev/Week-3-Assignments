public class DemoBook {
    public static void main(String[] args) {
        Book book1 = new Book();
        book1.setTitle("The Shining");
        book1.setPages(450);

        Textbook book2 = new Textbook();
        book2.setTitle("Arithmetic");
        book2.setPages(200);
        book2.setGradeLevel(4);

        System.out.println("Book 1 is " + book1.getTitle() + " with " + book1.getPages() + " pages.");
        System.out.println("Book 2 is " + book2.getTitle() + " with " + book2.getPages() + " pages. It is for grade level " + book2.getGradeLevel() + ".");
    }
}
