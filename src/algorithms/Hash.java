
package algorithms;

import java.util.Arrays;

public class Hash {

    String[][] array;
    boolean[][] isvisited;
    int playerI;
    int playerJ;

    public Hash(String[][] array,boolean [][]isvisited, int playerI, int playerJ) {
        this.array = array;
        this.isvisited=isvisited;
        this.playerI = playerI;
        this.playerJ = playerJ;
    }
    

    @Override
public int hashCode() {
    int result = Arrays.deepHashCode(array);
    result = 31 * result + Arrays.deepHashCode(isvisited);
    result = 31 * result + playerI;
    result = 31 * result + playerJ;
    return result;
}

@Override
public boolean equals(Object obj) {
    if (this == obj)
        return true;
    if (!(obj instanceof Hash))
        return false;

    Hash other = (Hash) obj;

    return playerI == other.playerI &&
           playerJ == other.playerJ &&
           Arrays.deepEquals(array, other.array) &&
           Arrays.deepEquals(isvisited, other.isvisited);
}

}

