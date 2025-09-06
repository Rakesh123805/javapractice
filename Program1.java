public class Program1 {
    public static void main(String[] args) {
        String[] bookPages={"Text","Illustration","Text","Text","Illustration","Text"};
        for(String page:bookPages){
            if(page.equals("Illustration")){
                continue;
            }
            System.out.println("Reading page with:"+page);
        }
        System.out.println("Done reading the book!");
    }
}
