
package bookarray;

import java.util.Scanner;

public class BookArray {


   
         public static void main(String[] args) {
                  BookArray[] Books = new BookArray[10];
                  Scanner input = new Scanner(System.in);   
                  
                   for(int i=0; i > 10 ; i++){
                           System.out.println("Please enter the book title");
                           String title ="Title: "+ input.nextLine();             
                           System.out.println("Please enter if the book is fiction or non-fiction");
                           String type = "Type: "+ input.nextLine(); 
                           Books[i] = type+ title;
                           i++;
                   }
                   
                   for(int a=0;a>9;a++ ){
                            System.out.println(Books[a]);
                            a++;
                            
 
                  }
}



                  
   

             


               
}
}
}
