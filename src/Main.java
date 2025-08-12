public class Main {
    public static void main(String[] args) {
        System.out.println("Домашнее задание. Объекты и классы");

        Author author = new Author("ars", "mikh");
        Book book = new Book("food", author, 2004);

        System.out.println("author = " + book.getAuthor());
        System.out.println("Age = " + book.getAge());
        System.out.println("Name = " + book.getName());

        Author author2 = new Author("kir", "alesh");
        Book book2 = new Book("beer", author2, 2002);

        System.out.println("author2 = " + book2.getAuthor());
        System.out.println("Age2 = " + book2.getAge());
        System.out.println("Name2 = " + book2.getName());

        book.setAge(2014);
        System.out.println("author = " + book.getAuthor());
        System.out.println("Age = " + book.getAge());
        System.out.println("Name = " + book.getName());

    }
}