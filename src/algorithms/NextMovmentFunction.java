
package algorithms;

import java.util.Scanner;

public class NextMovmentFunction {

    Scanner in = new Scanner(System.in);

    int numOfRow;
    int numOfColumn;
    int red, green, blue, yellow;
    boolean[][] isvisited = new boolean[numOfRow][numOfColumn];
    String[][] array = new String[numOfRow][numOfColumn];

    public NextMovmentFunction(int numOfRow, int numOfColumn, String[][] array, boolean[][] isvisited, int red, int green, int blue, int yellow) {
        this.array = array;
        this.isvisited = isvisited;
        this.numOfRow = numOfRow;
        this.numOfColumn = numOfColumn;
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.yellow = yellow;

    }

    public boolean CheckColor() {
        int r = 0, g = 0, b = 0, y = 0;
        for (int i = 0; i < numOfRow; i++) {
            for (int j = 0; j < numOfColumn; j++) {
                switch (array[i][j]) {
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

        return (r == red && g == green && b == blue && y == yellow);
    }

    public void movment() {

        System.out.println("you have four direction ");
        System.out.println(" Top ");
        System.out.println(" Right ");
        System.out.println(" Left");
        System.out.println(" Down");

        String Symbol;

        red = 1;
        green = 1;
        blue = 1;
        yellow = 1;
        outerloop:
//        while (true) {
        for (int i = 0; i < numOfRow; i++) {
            for (int j = 0; j < numOfColumn; j++) {
                while (true) {
                    if (i < 0 || j < 0 || i > numOfRow - 1 || j > numOfColumn - 1) {
                        
                        break outerloop;
                    } else {
                        if (i == 0 && j == 0) {
                            array[i][j] = "red";
                            isvisited[i][j] = true;
                            System.out.println("enter symbol of movement 1");
                            System.out.println("now you are in cell(" + i + "," + j + ")");
                            Symbol = in.next();
                            if ((Symbol.equals("Top")) || (Symbol.equals("Left"))) {
                                System.out.println("loser ");
                                break outerloop;
                            } else if (Symbol.equals("Right")) {
                                j++;
                                isvisited[i][j] = true;

                                if (array[i][j].equals("white")) {
                                    array[i][j] = array[i][j - 1];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    array[i][j] = array[i][j];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                }
                            } else if (Symbol.equals("Down")) {
                                i++;
                                isvisited[i][j] = true;
                                if (array[i][j].equals("white")) {
                                    array[i][j] = array[i - 1][j];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    array[i][j] = array[i][j];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                }

                            }

                        }

                        if (i == 0 && j == numOfColumn - 1) {
                            isvisited[i][j] = true;
                            System.out.println("enter symbol of movement 2");
                            System.out.println("now you are in cell(" + i + "," + j + ")");
                            Symbol = in.next();
                            if ((Symbol.equals("Top")) || (Symbol.equals("Right"))) {
                                System.out.println("loser ");
                                break outerloop;
                            } else if (Symbol.equals("Left")) {
                                j--;
                                if (isvisited[i][j]) {
                                    array[i][j] = array[i][j + 1];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i][j + 1];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            } else if (Symbol.equals("Down")) {
                                i++;
                                if (isvisited[i][j]) {
                                    array[i][j] = array[i - 1][j];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i - 1][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            }
                        }

                        if (i == numOfRow - 1 && j == 0) {
                            isvisited[i][j] = true;
                            System.out.println("enter symbol of movement 3");
                            System.out.println("now you are in cell(" + i + "," + j + ")");
                            Symbol = in.next();
                            if ((Symbol.equals("Down")) || (Symbol.equals("Left"))) {
                                System.out.println("loser ");
                                break outerloop;
                            } else if (Symbol.equals("Right")) {
                                j++;
                                if (isvisited[i][j]) {
                                    array[i][j] = array[i][j - 1];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;

                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i][j - 1];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            } else if (Symbol.equals("Top")) {
                                i--;
                                if (isvisited[i][j]) {
                                    array[i][j] = array[i + 1][j];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i + 1][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            }
                        }

                        if (i == numOfRow - 1 && j == numOfColumn - 1) {
                            isvisited[i][j] = true;
                            System.out.println("enter symbol of movement 4");
                            System.out.println("now you are in cell(" + i + "," + j + ")");
                            Symbol = in.next();
                            if ((Symbol.equals("Down")) || (Symbol.equals("Right"))) {
                                System.out.println("loser ");
                                break outerloop;
                            } else if (Symbol.equals("Left")) {
                                j--;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i][j + 1];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i][j + 1];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }

                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            } else {
                                i--;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i + 1][j];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i + 1][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            }
                        }

                        if (i == 0 && (j > 0 && j < numOfColumn - 1)) {
                            isvisited[i][j] = true;
                            System.out.println("enter symbol of movement 5");
                            System.out.println("now you are in cell(" + i + "," + j + ")");
                            Symbol = in.next();
                            if (Symbol.equals("Top")) {
                                System.out.println("loser ");
                                break outerloop;
                            } else if (Symbol.equals("Right")) {
                                j++;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i][j - 1];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i][j - 1];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            } else if (Symbol.equals("Left")) {
                                j--;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i][j + 1];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i][j + 1];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            } else if (Symbol.equals("Down")) {
                                i++;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i - 1][j];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i - 1][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            }
                        }

                        if (j == 0 && (i > 0 && i < numOfRow - 1)) {
                            isvisited[i][j] = true;
                            System.out.println("enter symbol of movement 6");
                            System.out.println("now you are in cell(" + i + "," + j + ")");
                            Symbol = in.next();
                            if (Symbol.equals("Left")) {
                                System.out.println("Loser");
                                break outerloop;
                            } else if (Symbol.equals("Right")) {
                                j++;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i][j - 1];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i][j - 1];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            } else if (Symbol.equals("Top")) {
                                i--;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i + 1][j];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i + 1][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            } else if (Symbol.equals("Down")) {
                                i++;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i - 1][j];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i - 1][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            }

                        }

                        if (i == numOfRow - 1 && (j > 0 && j < numOfColumn - 1)) {
                            isvisited[i][j] = true;
                            System.out.println("enter symbol of movement 7");
                            System.out.println("now you are in cell(" + i + "," + j + ")");
                            Symbol = in.next();
                            if (Symbol.equals("Down")) {
                                System.out.println("Loser");
                                break outerloop;

                            } else if (Symbol.equals("Right")) {
                                j++;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i][j - 1];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i][j - 1];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            } else if (Symbol.equals("Left")) {
                                j--;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i][j + 1];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i][j + 1];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            } else if (Symbol.equals("Top")) {
                                i--;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i + 1][j];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i + 1][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            }
                        }

                        if (i > 0 && i < numOfRow - 1 && j == numOfColumn - 1) {
                            isvisited[i][j] = true;
                            System.out.println("enter symbol of movement 8");
                            System.out.println("now you are in cell(" + i + "," + j + ")");
                            Symbol = in.next();
                            if (Symbol.equals("Right")) {
                                System.out.println("loser ");
                                break outerloop;
                            } else if (Symbol.equals("Top")) {
                                i--;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i + 1][j];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i + 1][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            } else if (Symbol.equals("Left")) {
                                j--;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i][j + 1];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i][j + 1];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            } else if (Symbol.equals("Down")) {
                                i++;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i - 1][j];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i - 1][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            }
                        }

                        if ((i > 0 && j > 0) && (i < numOfRow - 1 && j < numOfColumn - 1)) {
                            isvisited[i][j] = true;

                            System.out.println("Enter a Symbol 9 ! ");
                            System.out.println("now you are in cell(" + i + "," + j + ")");
                            Symbol = in.next();
                            if (Symbol.equals("Top")) {
                                i--;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i + 1][j];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i + 1][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            } else if (Symbol.equals("Down")) {
                                i++;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i - 1][j];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i - 1][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            } else if (Symbol.equals("Right")) {
                                j++;

                                if (isvisited[i][j]) {
                                    array[i][j] = array[i][j - 1];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i][j - 1];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }
                            } else {
                                j--;
                                if (isvisited[i][j]) {
                                    array[i][j] = array[i][j + 1];
                                    PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                    printarray.PrintArray();
                                    if (CheckColor()) {
                                        System.out.println(" Winner! You matched the required colors!");
                                        break outerloop;
                                    }
                                } else {
                                    isvisited[i][j] = true;
                                    if (array[i][j].equals("white")) {
                                        array[i][j] = array[i][j + 1];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You match the require color!");
                                            break outerloop;
                                        }
                                    } else {
                                        array[i][j] = array[i][j];
                                        PrintArrayElement printarray = new PrintArrayElement(array, numOfRow, numOfColumn);
                                        printarray.PrintArray();
                                        if (CheckColor()) {
                                            System.out.println(" Winner! You matched the required colors!");
                                            break outerloop;
                                        }
                                    }
                                }

                            }
                        }
                    }
                }
            }

        }

    }
}
