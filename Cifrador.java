import java.util.Scanner;
public class Cifrador {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        char[][] acentos = {
                {'A', 'Á', 'À', 'Â', 'Ã'},
                {'E', 'É', 'Ê','È'},
                {'I', 'Í','Î','Ì'},
                {'O', 'Ó', 'Ô', 'Õ','Ò'},
                {'U', 'Ú','Û','Ù'},
                {'C', 'Ç'}
        };
        char[] alf= "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        char[][] car = {
                {'0','1','2','3','4','5','6','7','8','9'},
                {'.', ',', ';', ':', '!', '?'},
                {'@', '#', '$', '%', '&', '*', '(', ')', '-', '_', '+', '=',' '},
                {'/', '\\', '|', '<', '>', '[', ']', '{', '}', '"','`','´','~','^','¨'}
        };
        while (true){

        System.out.println("deseja cifrar(1) , descifrar(2) ou sair(3)");
        String d= scan.nextLine();
        if(d.equals("1")){
            cifrar(scan,car,acentos,alf);
        } else if (d.equals("2")) {
            descifrar(scan,car,acentos,alf);
        }
        else{if (d.equals("3")){
            break;
        }else
            System.out.println("escolha incorreta");
        }
        }
    }
    public static void cifrar(Scanner s,char[][] car,char[][] a,char[] al){
        System.out.println("digite a frase a ser cifrada");
        String  frase = s.nextLine();
        System.out.println("digite quantos pulos quer dar");
        int  pulo = s.nextInt();
        s.nextLine();
        frase=frase.toUpperCase();
        for (int j = 0; j < car.length; j++) {
                for (int k = 0; k < car[j].length; k++) {
                    String letra = String.valueOf(car[j][k]);
                    frase=frase.replace(letra,"");
                    }

              }
        for(int i = 0; i<a.length;i++){
            for (int j = 1; j <a[i].length ; j++) {
                String letra = String.valueOf(a[i][j]);
                frase=frase.replace(letra,String.valueOf(a[i][0]));
            }
        }
        char c[]= frase.toCharArray();
        for (int i = 0; i < c.length; i++) {
            for (int j = 0; j < al.length; j++) {
                if (c[i]==al[j]){
                    c[i]=al[(j+pulo)%al.length];
                    break;
                }
            }
        }
        System.out.println(new String(c));
    }
    public static void descifrar (Scanner s,char[][] car,char[][] a,char[] al){
        System.out.println("digite a frase a ser descifrada");
        String  frase = s.nextLine();
        System.out.println("digite quantos pulos quer voltar");
        int  pulo = s.nextInt();
        s.nextLine();
        frase=frase.toUpperCase();
        for (int j = 0; j < car.length; j++) {
            for (int k = 0; k < car[j].length; k++) {
                String letra = String.valueOf(car[j][k]);
                frase=frase.replace(letra,"");
            }

        }
        for(int i = 0; i<a.length;i++){
            for (int j = 1; j <a[i].length ; j++) {
                String letra = String.valueOf(a[i][j]);
                frase=frase.replace(letra,String.valueOf(a[i][0]));
            }
        }
        char c[]= frase.toCharArray();
        for (int i = 0; i < c.length; i++) {
            for (int j = 0; j < al.length; j++) {
                if (c[i]==al[j]){
                    c[i]=al[(j-pulo + al.length)%al.length];
                    break;
                }
            }
        }
        System.out.println(new String(c));
    }
}

