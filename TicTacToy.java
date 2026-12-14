import java.util.*;
public class TicTacToy {
    static char curPlayer='X';
    static char[][] arr={
        {' ',' ',' '},
        {' ',' ',' '},
        {' ',' ',' '}
    };
    static void board(){
        for(int i=0;i<3;i++){
            System.out.println(".............");
            for(int j=0;j<3;j++){
                System.out.print("| "+arr[i][j]+" ");
            }
            System.out.println("|");
        }
        System.out.println("..............");
    }
    static boolean isValid(int row,int col){
        if(row<0 || row>2 || col<0 || col>2){
            return false;
        }
        if(arr[row][col]!=' '){
            return false;
        }
        return true;
    }
    static boolean isWinner(){
        for(int i=0;i<3;i++){
            if(arr[i][0]==curPlayer && arr[i][1]==curPlayer && arr[i][2]==curPlayer){
                return true;
            }
        }
        for(int i=0;i<3;i++){
            if(arr[0][i]==curPlayer && arr[1][i]==curPlayer && arr[2][i]==curPlayer){
                return true;
            }
        }
        if(arr[0][0]==curPlayer && arr[1][1]==curPlayer && arr[2][2]==curPlayer){
            return true;
        }
        if(arr[0][2]==curPlayer && arr[1][1]==curPlayer && arr[2][0]==curPlayer){
            return true;
        }
        return false;
    }
    static boolean draw(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(arr[i][j]==' '){
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        while(true){
            board();
            System.out.println("player " + curPlayer + " turn");
            int row=sc.nextInt();
            int col=sc.nextInt();
            if(!isValid(row,col)){
                System.out.println("Invalid option");
                continue;
            }
            arr[row][col]=curPlayer;
            if(isWinner()){
                board();
                System.out.println(curPlayer + " wins");
                break;
            }
            if(draw()){
                board();
                System.out.println("draw");
                break;
            }
            curPlayer=(curPlayer=='X')? 'O' : 'X';
        }
    }
}
