import java.util.Scanner;
class Restarunt{
public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("welcome to ace restuarant");
    System.out.println("please enter your name:");
   String str=sc.nextLine();
   System.out.println("Hey "+str+", what do you like to have?");
   System.out.println("1.veg pulao - 40rs");
   System.out.println("2.curd rice - 35rs");
   System.out.println("3.chicken curry - 120rs");
   System.out.println("4.chicken biryani - 150rs");
   System.out.println("double ka meeta - 25rs");
   System.out.println("select from the menu:");
   int n=sc.nextInt();

   switch(n){
    case 1:
        System.out.println("enter your quntity:");
        int a=sc.nextInt();
        System.out.println("you selected veg pulao,pay "+a*40); 
        
        int amt=sc.nextInt();
        if(amt==a*40){
        System.out.println("order placed");
        }else{
            System.out.println("invalid amount , retry!");
        }
        break;
        case 2:
        System.out.println("enter your quntity:");
        int b=sc.nextInt();
        System.out.println("you selected curd rice,pay "+b*35); 
       int amount=sc.nextInt();
        if(amount==b*35){
        System.out.println("order placed");
        }else{
            System.out.println("invalid amount , retry!");
        }
        
        break;
        case 3:
        System.out.println("enter your quntity:");
        int c=sc.nextInt();
        System.out.println("you selected chicken curry,pay "+c*120); 
       int amt1=sc.nextInt();
        if(amt1==c*120){
        System.out.println("order placed");
        }else{
            System.out.println("invalid amount , retry!");
        }
        
        
        break;
        case 4:
        System.out.println("enter your quntity:");
        int d=sc.nextInt();
        System.out.println("you selected chicken biryani,pay "+d*150); 
        int amt2=sc.nextInt();
        if(amt2==d*120){
        System.out.println("order placed");
        }else{
            System.out.println("invalid amount , retry!");
        }
        
        break;
        case 5:
        System.out.println("enter your quntity:");
        int e=sc.nextInt();
        System.out.println("you selected double ka meeta,pay "+e*25); 
      int amt3=sc.nextInt();
        if(amt3==e*25){
        System.out.println("order placed");
        }else{
            System.out.println("invalid amount , retry!");
        }
         
        
        break;
        default:
            System.out.println("invalid option");
   }
}
}