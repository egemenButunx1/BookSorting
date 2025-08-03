import java.util.Comparator;

public class BookComparable2 implements Comparator<Book>{

    @Override
    public int compare(Book o1, Book o2) {
        return o1.getPagenumber()-o2.getPagenumber();
        
    }
    
    
}
