public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("Allan B. Downey", "Think Java", "9781492072508");
        Book book2 = new Book("Rachel Cusk", "Omrids", "9788763851664");
        Book book3 = new Book("Yuval Noah Harari", "Sapiens", "9780062316097");

        Member member1 = new Member("Jakob", 1);
        Member member2 = new Member("Mike", 2);
        Member member3 = new Member("Mads", 3);

        book1.loanBook(member1);
        System.out.println(book1);
        System.out.println(member1);

    }
}
