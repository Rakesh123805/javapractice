public class Working {
    public static String findBookTitle(String bookTitle){
        String[] books={"MCA","MBA","BE"};
        for(String book:books){
            if(book.equals(bookTitle)){
                System.out.println("Hi!");
                return book;
            }
        }
        return null;
    }
    public static void main(String[] args) {
        System.err.println("Hello");
        System.out.println(findBookTitle("MCA"));
    }
}
