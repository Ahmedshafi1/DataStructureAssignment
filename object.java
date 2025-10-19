package dataStracture;
class book{
    String title;
    String Authory;
    int year;
    //No arg Cons  or, default  constractor
    book(){
        title =" Siirada Rasuulka";
        Authory =" Ahmed Shaafi";
        year =2025;
    }

    //parametrize Constructor
    book( String ntitle, String nAuthory, int nyear ){
        title = ntitle;
       Authory=nAuthory;
        year=nyear;


    }

    //Methods - Display
    void  display(){
        System.out.println("Your title" + title);
        System.out.println("Your book Authory Name " +Authory);
        System.out.println("publishd year " +year);
    }

}




public class object {
 public static void main(String[] arg){

     // creating my object
     book B1 =new book();

     //to access
     B1.display();


     book b2 =new book(" xisnul Muslim"," ali",1960);

     b2.display();

     book b3 =new book(" Arbaciin 40"," ali",1960);

     b3.display();


 }
}
