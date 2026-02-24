public class Neighborhoods {

    // arboles en el anillo interno
    public int countTrees(int[][] map, int row, int col) {
        int count = 0;

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                // casilla central del vecindario
                if (i == 0 && j == 0) {
                    continue;
                }

                // verifica los limites del mapa
                if (row + i < 0 || row + i >= map.length || col + j < 0 || col + j >= map[0].length) {
                    continue;
                }

                if (map[row + i][col + j] == Consts.TREE) {
                    count++;
                }
            }
        } return count;
    }

    // animales en el anillo interno
    public int countAnimals(int[][] map, int row, int col) {
        int count = 0;

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                // casilla central del vecindario
                if (i == 0 && j == 0) {
                    continue;
                }

                // verifica los limites del mapa
                if (row + i < 0 || row + i >= map.length || col + j < 0 || col + j >= map[0].length) {
                    continue;
                }

                if (map[row + i][col + j] == Consts.ANIMAL) {
                    count++;
                }
            }
        } return count;
    }

    // agua en el anillo interno
    public int countWater(int[][] map, int row, int col) {
        int count = 0;

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                // casilla central del vecindario
                if (i == 0 && j == 0) {
                    continue;
                }

                // verifica los limites del mapa
                if (row + i < 0 || row + i >= map.length || col + j < 0 || col + j >= map[0].length) {
                    continue;
                }

                if (map[row + i][col + j] == Consts.WATER) {
                    count++;
                }
            }
        } return count;
    }

    // las casillas de agua de arriba en el anillo interno
    public int countWaterAbove(int[][] map, int row, int col) {
        int count = 0;
        // casilla de la fila superior
        int rowAbove = row - 1;

        // si existe una casilla arriba
        if (rowAbove >= 0) {

            // casilla de arriba a la izquierda
            if (col - 1 >= 0 && map[rowAbove][col - 1] == Consts.WATER) count++;

            // casilla de arriba del centro
            if (map[rowAbove][col] == Consts.WATER) count++;

            // casilla de arriba a la derecha
            if (col + 1 < map[0].length && map[rowAbove][col + 1] == Consts.WATER) count++;
        }
        return count;
    }

    // arboles en el anillo externo
    public int countExternalTrees(int[][] map, int row, int col) {
        int count = 0;

        for (int i = -2; i <= 2; i++) {
            for (int j = -2; j <= 2; j++) {
                // casilla central del vecindario
                if (i == 0 && j == 0) {
                    continue;
                }

                // limites del mapa
                if (row + i < 0 || row + i >= map.length || col + j < 0 || col + j >= map[0].length) {
                    continue;
                }

                // exluye a las casillas internas
                // math.abs devuelve el valor absoluto
                if (Math.abs(i) <= 1 && Math.abs(j) <= 1) {
                    continue;
                }


                if (map[row + i][col + j] == Consts.TREE) {
                    count++;
                }
            }
        } return count;
    }

    // animales en el anillo externo (no se usa)
    public int countExternalAnimals(int[][] map, int row, int col) {
        int count = 0;

        for (int i = -2; i <= 2; i++) {
            for (int j = -2; j <= 2; j++) {
                // casilla central del vecindario
                if (i == 0 && j == 0) {
                    continue;
                }

                // limites del mapa
                if (row + i < 0 || row + i >= map.length || col + j < 0 || col + j >= map[0].length) {
                    continue;
                }

                // exluye a las casillas internas
                if (Math.abs(i) <= 1 && Math.abs(j) <= 1) {
                    continue;
                }


                if (map[row + i][col + j] == Consts.ANIMAL) {
                    count++;
                }
            }
        } return count;
    }

    // agua en el anillo externo
    public int countExternalWater(int[][] map, int row, int col) {
        int count = 0;

        for (int i = -2; i <= 2; i++) {
            for (int j = -2; j <= 2; j++) {
                // casilla central del vecindario
                if (i == 0 && j == 0) {
                    continue;
                }

                // limites del mapa
                if (row + i < 0 || row + i >= map.length || col + j < 0 || col + j >= map[0].length) {
                    continue;
                }

                // exluye a las casillas internas
                if (Math.abs(i) <= 1 && Math.abs(j) <= 1) {
                    continue;
                }


                if (map[row + i][col + j] == Consts.WATER) {
                    count++;
                }
            }
        } return count;
    }

    public int countNeighborhoods(int a, int b) {
        return a + b;
    }
}