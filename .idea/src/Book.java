
public class Book {
    final String bookTitle;
    final String author;
    final String ISBN;
    Member loanedBy = null;

    public Book(String bookTitle, String author, String ISBN){
        this.bookTitle = bookTitle;
        this.author = author;
        this.ISBN = ISBN;
    }
    public boolean isAvailable(){
        return loanedBy == null;
    }

    public boolean loanBook(Member member) {
        if (isAvailable()) {
            loanedBy = member;
            return true;
        }
        return false;
    }

    public void returnBook(){
        loanedBy = null;
    }

    public String toString(){
        String status = loanedBy == null ? "Ledig" : "Udlånt til:\n" + loanedBy;
        return String.format("""
                Book Titel: %s
                Author: %s
                ISBN: %s
                %s
                """, bookTitle, author, ISBN, status);
    }
}