
package book_ice;

import java.util.Scanner;

abstract class Book {
         public String title;
         public Double price;
         public String type;
         
         public Book(String title){
              this.title=title;
                  
         }

         public String getTitle() {
                  return title;
         }

         public String getPrice() {
                  return price;
         }
         
         public void setPrice(){
                  if ("Fiction".equals(this.type)){
                          this.price=Fiction.price;
                  }else if("NonFiction".equals(this.type)){
                           this.price=NonFiction.price;
                  }                          
         }    
         public void main(String[] args) {
                  Scanner input = new Scanner(System.in); 
                  UseBooks useBooks = new UseBooks();
                  System.out.println("Do you want to add a fiction or non-fiction book");
                  this.type = input.nextLine();
                  UseBooks.useBooks();
                  
                  System.out.println("Book type:"+type);
                  System.out.println("Book title:"+title);   
                  System.out.println("Book price: $"+price);
         }
}

class Fiction extends Book {
        
         
         public static void setPriceFiction(){
                  double price =24.99; 
         }

         public Fiction(Double price) {
                  super(price);
                  
         }
         
}
class NonFiction extends Book{

         public NonFiction(Double price) {
                  super(price);
         }
        
         @Override
          public void setPrice(){
                   double price =37.99;    
                  
         }
}
 

