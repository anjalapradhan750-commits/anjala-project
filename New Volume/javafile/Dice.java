public class Dice{

    public static void main(String[]args){

        System.out.println("possible three digits combinations from the dice:");
        for(int i=1;i<=6;i++){
            for(int j=1;j<=6;j++){
                for(int k=1;k<=6;k++){
                    System.out.println("" +i+j+k);
                }
            }
        }
    }
}


