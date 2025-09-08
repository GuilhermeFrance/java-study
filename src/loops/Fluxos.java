package loops;

// if else, switch, while, do
public class Fluxos {
    public static void main(String[] args) {
        int x = 10;
        if (x > 5) {
            System.out.println("Maior que 5");
        } else {
            System.out.println("Menor que 5");
        }

        switch (7) {
            case 1:System.out.println("um");
            case 10:System.out.println("dez");    
            default:System.out.println("outro");
                
        }



        int y = 5;
        while (y < 8) {
            y++;
            System.out.println("y = " + y);
        }
        
        int z = 0;
        do{
            z++;
            z=z*2;
            System.out.println("z = " + z);
        }while(z<100);
         
    }   
}
