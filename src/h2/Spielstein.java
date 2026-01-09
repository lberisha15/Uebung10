package h2;

public class Spielstein {
    private int currentRow;
    private int currentCol;
    private Spielbrett brett;
    public Spielstein(Spielbrett brett, int indexRow,int indexCol){
        this.brett = brett;
        this.currentCol = indexCol;
        this.currentRow = indexRow;
    }
    public int getCurrentRow() {
        return currentRow;
    }
    private boolean movesOut(){
        Feld currentFeld = brett.getBrett()[currentRow][currentCol];
        char direction = currentFeld.getDirection();
        int newRow = currentRow;
        int newCol = currentCol;
        if(direction == 'U'){
            newRow = newRow -1;
        }
        if(direction == 'D'){
            newRow = newRow +1;
        }
        if(direction == 'L'){
            newCol = newCol -1;
        }
        if(direction == 'R'){
            newCol = newCol +1;
        }
        if(newRow < 0){
            return true;
        }else if(newRow >= brett.getDim()){
            return true;
        }else if(newCol < 0 ){
            return true;
        }else if(newCol >= brett.getDim()){
            return true;
        }else{
            return false;
        }
    }
    public void go (int n){

        while(n>0){
            Feld currentFeld = brett.getBrett()[currentRow][currentCol];
            char direction = currentFeld.getDirection();
            if(currentFeld.isBoese() == true){
                n--;
                continue;
            }
            if(movesOut() == true){
                n--;
                continue;
            }
            if(direction == 'U'){
                currentRow = currentRow -1;
            }
            if(direction == 'D'){
                currentRow = currentRow +1;
            }
            if(direction == 'L'){
                currentCol = currentCol -1;
            }
            if(direction == 'R'){
                currentCol = currentCol +1;
            }
            n--;
        }
    }

    public void setCurrentRow(int currentRow){
        this.currentRow =currentRow;
    }
    public int getCurrentCol(){
        return currentCol;
    }
    public void setCurrentCol(int currentCol){
        this.currentCol = currentCol;
    }
    public Spielbrett getBrett(){
        return brett;
    }
    public void setBrett(Spielbrett brett){
        this.brett = brett;
    }


}
