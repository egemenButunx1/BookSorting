import java.util.HashSet;
import java.util.TreeSet;

import javax.swing.text.html.parser.Element;

public class Main {
  

    public static void main(String[] args) {
        Book b1 = new Book("Alice", 25, "Mhmet", 2025);
         Book b2 = new Book("Evrim", 225, "Alex", 2023);
          Book b3 = new Book("Matematik", 265, "Faruk", 2022);
           Book b4 = new Book("Fizik", 259, "Leman", 2021);
            Book b5 = new Book("Kimya", 250, "Osman", 2019);

            TreeSet<Book> treeSet1 = new TreeSet<>(new BookComparable());
            treeSet1.add(b1);
                  treeSet1.add(b2);
                     treeSet1.add(b3);
                        treeSet1.add(b4);
                           treeSet1.add(b5);

               System.out.println("Bu İsme göre sıralanmış halidir.");
        for(Book i : treeSet1) {
            System.out.println(i);

        }    
        
      

        System.out.println("Bu ise sayfa sayısına göre sıralanmış halidir.");
        TreeSet<Book> treeSet= new TreeSet<>(new BookComparable2());
         treeSet.addAll(treeSet1);
         for (Book b : treeSet) {
            System.out.println(b);
        }
        
    }
}
