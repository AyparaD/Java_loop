//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class main {
    public static void main(String[] args) {
//*Task-1*/
    int eded = 0;
        if(eded>0){
        System.out.println("Musbet eded");
    }
       else if (eded==0){
        System.out.println("Beraberdi sifir");
      }
        else {
            System.out.println("Menfi eded");
        }


//*task-2*/

        int eded1 = 5;
           if (eded % 2 == 0) {
            System.out.println("cut");
        }
            else {
            System.out.println("tek");
        }

//*task-3*/

        int age = 18;
        if (age>0 && age<12){
            System.out.println("Usaq");
        }

        else if (age>13 && age<19){
            System.out.println("Yeniyetme");
        }

        else{
            System.out.println("Boyuk");
        }

//*task-4*/

      int a = 4;
      int b = 5;
      if (a>b){
          System.out.println(a);
      }
      else{
          System.out.println(b);
      }

//*task-5*/
      int bal = 98;
      if ( bal <= 45){
            System.out.println("Kesildi");
        }
      else if (bal>=50 && bal <=69){
           System.out.println("Kafi");
        }
      else if (bal>=70 && bal<=89){
            System.out.println("Yaxsi");
        }
      else{
            System.out.println("Ela");
        }
//*task-6*/
        String  username = "admin";
        String  password = "1234";
        if(username=="admin" && password=="1234"){
            System.out.println("Giriş uğurludur");
        }
        else{
            System.out.println("Username və ya password yanlışdır");
        }

//*task-7*/
        int gun = 7;
        switch(gun){
            case 1:
                System.out.println("Bazar ertesi");
                break;
            case 2:
                System.out.println("Cersenbe axsami");
                break;
            case 3:
                System.out.println("Cersenbe");
                break;
            case 4:
                System.out.println("Cume axsami");
                break;
            case 5:
                System.out.println("Cume");
                break;
            case 6:
               System.out.println("Senbe");
                break;
           case 7:
               System.out.println("Bazar");
                break;
        }
//*task-8*/
        for(int d=1; d<=10; d++){
            System.out.println(d);
        }

//*task-9*/
        for(int d=10; d>=1; d--){
            System.out.println(d);
        }

//*task-10*/
        for(int f=1; f<=20; f++){
            if(f%2==0){
                System.out.println(f);
            }
        }

//*task-11*/
        for(int f=1; f<=15; f++){
            if(f%2>0){
                System.out.println(f);
            }
        }

//*task-12*/
        int sum  = 0;
        for(int h=1; h<=5; h++){
           sum += h;
        }
            System.out.println(sum);

/*task-13*/
        int eded2 = 4;
        for(int l=1; l<=10; l++){
        System.out.println(eded2 + "*" + l + "=" + (eded2 * l));
        }

/*task14*/
        String soz = "yes";
        int count = 7;
        for(int w = 0; w<=count; w++)
        {    System.out.println(soz);
        }

/*task-15*/
       int q = 1;
       while(q<=5){
           System.out.println("Salam Java");
           q++;
       }

/*task-16*/
       int u = 1;
       int sum1 = 0;
       while(u<=7){
       sum1 += u;
       u++;
       }
        {
            System.out.println(sum1);
        }
/*task-17*/
        for(int j=1; j<=30; j++){
            if(j%3==0){
            System.out.println(j);
            }
        }
/*task-18*/
       int m = 5;
       while(m>=0){
           System.out.println(m);
      }

/*task19*/
       String correct_password = "java123";
       String entered_password = "";
       while(entered_password != correct_password) {
           entered_password = "java123";
           if (entered_password == correct_password)
           System.out.println("Welcome");
           else{
               System.out.println("Please enter password correcly!");
           }
       }

/*task-20*/
        int factorial = 1;
        for(int s=1;  s<=5; s++){
            factorial *= s;
        }
        System.out.println(factorial);
}}
