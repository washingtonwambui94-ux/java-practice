public class Loop {
    public static void main(String[] args) {
        /*
         * for(int time = 10; time >0; time-- ){
         * System.out.println(time + ", ");
         * }
         * System.out.println("Lauch success!");
         * for(int time = 1; time <= 10; time ++){
         * System.out.println(time + ", ");
         * }
         * System.out.println("Lauch overide!");
         */
        for(int i = 1; i <= 5 ; i ++){
            for(int j = 1; j<=i ; j++)
            System.out.print(i + "m ");
            System.out.println(" ");
        }
        for(int k = 5; k>=1; k--){
            for(int l = 1; l<=k; l++){
            System.out.print(k+ "m ");
            }
            System.out.println(" ");
        }
    }
}