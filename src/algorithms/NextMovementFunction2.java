package algorithms;

import com.sun.corba.se.impl.orbutil.graph.Graph;
import java.util.Scanner;
import java.util.Map;

public class NextMovementFunction2 {

    private final Scanner in = new Scanner(System.in);
    int numOfRow;
    int numOfColumn;
    String[][] array;
    boolean[][] isVisited;
    int redTarget, greenTarget, blueTarget, yellowTarget;
   
    public NextMovementFunction2(int numOfRow, int numOfColumn, String[][] array, boolean[][] isVisited, int red, int green, int blue, int yellow) {
        this.numOfRow = numOfRow;
        this.numOfColumn = numOfColumn;
        this.array = array;
        this.isVisited = isVisited;
        this.redTarget = red;
        this.greenTarget = green;
        this.blueTarget = blue;
        this.yellowTarget = yellow;

    }

    public boolean CheckColor() {
        int r = 0, g = 0, b = 0, y = 0;
        for (String[] row : array) {
            for (String cell : row) {
                switch (cell) {
                    case "red":
                        r++;
                        break;
                    case "green":
                        g++;
                        break;
                    case "blue":
                        b++;
                        break;
                    case "yellow":
                        y++;
                        break;
                }
            }
        }
        return (r == redTarget && g == greenTarget && b == blueTarget && y == yellowTarget);
    }

    public void movment() {
        System.out.println("you have four direction: Top, Right, Left, Down");

        for (int i = 0; i < numOfRow; i++) {
            for (int j = 0; j < numOfColumn; j++) {

                int currentRow = i;
                int currentCol = j;

                while (true) {

                    if (currentRow < 0 || currentCol < 0 || currentRow >= numOfRow || currentCol >= numOfColumn) {
                        System.out.println("Loser! You moved outside the grid boundaries.");
                        return;
                    }

                    if (currentRow == 0 && currentCol == 0) {
                        array[currentRow][currentCol] = "red";
                        isVisited[currentRow][currentCol] = true;
                    }

                    System.out.println("Enter movement (Top/Right/Left/Down). Current cell: (" + currentRow + "," + currentCol + ")");
                    String symbol = in.next();

                    int newRow = currentRow;
                    int newCol = currentCol;
//                    عم احفظ انا هون اللون السابق كرمال التعديل عمنطق الالوان 
                    String previousColor = array[currentRow][currentCol];

                    if (symbol.equals("Top")) {
                        newRow--;
                    } else if (symbol.equals("Right")) {
                        newCol++;
                    } else if (symbol.equals("Left")) {
                        newCol--;
                    } else if (symbol.equals("Down")) {
                        newRow++;
                    } else {
                        System.out.println("Invalid movement. Try again.");
                        continue;
                    }

                    if (newRow < 0 || newCol < 0 || newRow >= numOfRow || newCol >= numOfColumn) {
                        System.out.println("Loser! You moved outside the grid boundaries.");
                        return;
                    }


                    String newCellColor = array[newRow][newCol];

                    if (newCellColor.equals("white")) {
                       
                        array[newRow][newCol] = previousColor;
                        isVisited[newRow][newCol] = true;
                    }else if(newCellColor.equals("X")){
                        return ;
                    } 
                    else if (!isVisited[newRow][newCol]) {
                        
                        isVisited[newRow][newCol] = true;
                    } else {
                        
                        array[newRow][newCol] = previousColor;
                        
                    }

                    currentRow = newRow;
                    currentCol = newCol;

                    PrintArrayElement printArray = new PrintArrayElement(array, numOfRow, numOfColumn);
                    printArray.PrintArray();

                    if (CheckColor()) {
                        System.out.println(" Winner! You matched the required colors!");
                        return;
                    }
                }
            }
        }
    }
}
