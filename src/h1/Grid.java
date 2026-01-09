package h1;

public class Grid {
    private Cell[][] gridArray;

    public Grid(Cell[] cells, int gridRows, int gridCols) {
        this.gridArray = new Cell[gridRows][gridCols];
        for (int i = 0; i < gridRows; i++) {
            for (int j = 0; j < gridCols; j++) {
                gridArray[i][j] = new Cell(i, j);
            }
        }
        for (int i = 0; i < cells.length; i++) {
            Cell cell = cells[i];
            int row = cell.getIndexRow();
            int col = cell.getIndexCol();
            if (row >= 0 && row < gridRows && col >= 0 && col < gridCols) {
                gridArray[row][col].setAlive(true);

            }
        }
        for (int i = 0; i < gridRows; i++) {
            for (int j = 0; j < gridCols; j++) {
                gridArray[i][j].countLivingNeighbors(gridArray);

            }
        }

    }

    public Cell[][] getGridArray() {
        return gridArray;
    }

    public void setGridArray(Cell[][] gridArray) {
        this.gridArray = gridArray;
    }

    public void computeNextGen() {
        for (int nr = 0; nr < gridArray.length; nr++) {
            for (int nc = 0; nc < gridArray[0].length; nc++) {
                gridArray[nr][nc].countLivingNeighbors(gridArray);

            }
        }

        for (int nr = 0; nr < gridArray.length; nr++) {
            for (int nc = 0; nc < gridArray[0].length; nc++) {
                gridArray[nr][nc].setAlive(gridArray[nr][nc].isAliveNextGen());
            }
        }
    }
    public void computeGeneration(int n){
        for(int i=0; i<n; i++){
            computeNextGen();
        }
    }
}
