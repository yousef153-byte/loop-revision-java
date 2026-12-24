import java.util.Scanner;
public class App  {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in) ;
         char passclass ;
         double bagweight ;
         double excessweight ;
         double charge = 0 ;
         System.out.print ("Please enter passenger's class") ;
       passclass=input.next().charAt(0);
        System.out.print ("please enter bag weight") ;
        bagweight=input.nextDouble();
        switch (passclass) 
        {
        case 'F' :
        if ( bagweight >30)
        {
            excessweight = bagweight - 30 ;
            charge = excessweight * 10 ;

        }
        break ;
 case 'B' :
        if ( bagweight >25)
        {
            excessweight = bagweight - 25 ;
            charge = excessweight * 10 ;
    }
    break ;
    case 'E' :
        if ( bagweight >20)
        {
            excessweight = bagweight - 20 ;
            charge = excessweight * 10 ;
    }
    break ;
default  : 
System.out.print ("you entered invalid value");
}
System.out.print ("you must pay Extra change equal"+ charge);
}}
