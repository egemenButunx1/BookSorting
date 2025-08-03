public class Book extends BookComparable  {
    String bookname;
    int pagenumber;
    String writer;
    int publicationDate;
   
    public String getBookname() {
        return bookname;
    }
    public void setBookname(String bookname) {
        this.bookname = bookname;
    }
    public int getPagenumber() {
        return pagenumber;
    }
    public void setPagenumber(int pagenumber) {
        this.pagenumber = pagenumber;
    }
    public String getWriter() {
        return writer;
    }
    public void setWriter(String writer) {
        this.writer = writer;
    }
    public int getPublicationDate() {
        return publicationDate;
    }
    public void setPublicationDate(int publicationDate) {
        this.publicationDate = publicationDate;
    }
    public Book(String bookname, int pagenumber, String writer, int publicationDate) {
        this.bookname = bookname;
        this.pagenumber = pagenumber;
        this.writer = writer;
        this.publicationDate = publicationDate;
    }
    @Override
    public String toString() {
        return  
        "bookname:" + bookname +
        " pagenumber:" + pagenumber + 
        " Writer:"  + writer + 
        " PubliationDate:" + publicationDate;
        
        
        }
        
    }
    
    

