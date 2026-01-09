package h1;

public class Cell {
    private int indexRow;
    private int indexCol;
    private boolean alive;
    private int numLivingNeighbors;
    private boolean isAliveNextGen;

    public Cell(int indexRow, int indexCol, boolean alive){
        this.indexRow = indexRow;
        this.indexCol = indexCol;
        this.alive = alive;
    }
    public Cell(int indexRow, int indexCol){
        this.indexRow = indexRow;
        this.indexCol = indexCol;
    }
    public void countLivingNeighbors (Cell[][] gridArray){
        int count = 0;
        for(int nr = indexRow -1; nr <= indexRow +1; nr++){
            for(int nc = indexCol -1; nc <= indexCol +1; nc++){
                if(nr == indexRow && nc == indexCol){
                    continue;
                }
                if(nr >= 0 && nr < gridArray.length && nc >= 0 && nc < gridArray[0].length){
                    if(gridArray[nr][nc].isAlive()){
                        count++;
                    }
                }
            }
        }
        numLivingNeighbors = count;
        decideNextStatus();
    }
    private void decideNextStatus(){
        if(alive == true){
            if(numLivingNeighbors == 2 || numLivingNeighbors ==3){
                isAliveNextGen = true;
            }else{
                isAliveNextGen = false;
            }
        }else{
            if(numLivingNeighbors ==3){
                isAliveNextGen = true;
            }else{
                isAliveNextGen = false;
            }
        }
    }

    public int getIndexRow(){
        return indexRow;
    }
    public void setIndexRow(int indexRow){
        this.indexRow = indexRow;
    }
    public int getIndexCol(){
        return indexCol;
    }
    public void setIndexCol(int indexCol){
        this.indexCol = indexCol;
    }
    public boolean isAlive(){
        return alive;
    }
    public void setAlive(boolean alive){
        this.alive = alive;
    }
    public int getNumLivingNeighbors(){
        return numLivingNeighbors;
    }
    public void setNumLivingNeighbors(int numLivingNeighbors){
        this.numLivingNeighbors = numLivingNeighbors;
    }
    public boolean isAliveNextGen(){
        return isAliveNextGen;
    }
    public void setIsAliveNextGen(boolean isAliveNextGen){
        this.isAliveNextGen = isAliveNextGen;
    }
}
