
package book_ice;


class UseBooks {
         
         Book books = new Book();
         void useBooks(){
                  if ("Fiction".equals(books.type)) {
                           System.out.println("Please add the book name");
                           books.title=input.nextLine();
                           


                  }else if("Non-Fiction".equals(books.type)){
                          System.out.println("Please add the book name");
                           books.title=input.nextLine();

                  }
         }
         
}
