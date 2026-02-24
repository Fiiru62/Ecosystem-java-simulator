import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;

public class Ecosystem {
    ArrayList<generationsRecord> registers = new ArrayList<>();

    int w;
    int h;
    int g;
    String m;
    int s;

    int currentGeneration = 0;
    int n;

    int[][] map;
    Random random = new Random();

    public Ecosystem(int w, int h, int g, int s, String m) {
        this.w = w;
        this.h = h;
        this.g = g;
        this.s = s;
        this.m = m;

        this.map = new int[h][w];
        if ("rnd".equals(m)) {
            initMap();
        } else {
            customInitMap();
        }

    }

    private void initMap() {
        for (int row = 0; row < h; row++) {
            for (int col = 0; col < w; col++) {
                int value = random.nextInt(4);
                map[row][col] = value;
            }
        }
    }

    private void customInitMap() {
        int row = 0;
        int col = 0;

        // mapa en blanco
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                map[r][c] = Consts.BLANK;
            }
        }

        for (int i = 0; i < m.length() && row < h; i++) {
            char letter = m.charAt(i);

            // salto de fila
            if (letter == '#') {
                row++;
                col = 0;
            }
            else {
                // validaciones
                if (col < w) {
                    if (letter == '0') {
                        map[row][col] = Consts.BLANK;
                    } else if (letter == '1') {
                        map[row][col] = Consts.TREE;
                    } else if (letter == '2') {
                        map[row][col] = Consts.ANIMAL;
                    } else if (letter == '3') {
                        map[row][col] = Consts.WATER;
                    }
                    col++;
                }
            }
        }
    }

    public void showMap(int[][] mapToPrint) {
        for (int row = 0; row < h; row++) {
            for (int col = 0; col < w; col++) {
                int cell = mapToPrint[row][col];
                switch (cell) {
                    case Consts.BLANK: System.out.print("⚪"); break;
                    case Consts.TREE:  System.out.print("\uD83C\uDF33"); break;
                    case Consts.ANIMAL: System.out.print("\uD83D\uDC11"); break;
                    case Consts.WATER: System.out.print("\uD83D\uDCA7"); break;
                }
            }
            System.out.println();
        }
        //nextGeneration();
    }

    public void nextGeneration() {
        for (currentGeneration = 1; currentGeneration <= g; currentGeneration++) {
            System.out.println("Generación: " + currentGeneration);

            if (currentGeneration % 2 == 0) {
                // si es par
                pairGenerations();

            } else {
                // si es impar
                oddGenerations();
            }

            try {
                Thread.sleep(this.s);
            } catch (InterruptedException e) {
                System.err.println("La espera fue interrumpida: " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }

        generateRegister();
    }

    // generaciones pares
    private void pairGenerations() {
        int[][] nextMap = new int[h][w];
        // contador para validar el movimiento de los animales
        int[][] intentCount = new int[h][w];

        int[][] intendedR = new int[h][w];
        int[][] intendedC = new int[h][w];

        // inicializacion en valores imposibles
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                intendedR[r][c] = -1;
                intendedC[r][c] = -1;
            }
        }

        Neighborhoods neighborhoods = new Neighborhoods();
        // anillos internos
        int adjacentWater;
        int adjacentTree;

        // anillos externos
        int externalWater;
        int externalTree;

        // suma de los elementos de ambos anillos
        int totalWater;
        int totalTrees;

        //int adjacentAnimal;
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                int currentEntity = this.map[r][c];

                switch (currentEntity) {
                    case Consts.BLANK:
                        adjacentTree = neighborhoods.countTrees(this.map, r, c);
                        if (adjacentTree >= 2) {
                            nextMap[r][c] = Consts.TREE;
                        } else if (currentGeneration % 3 == 0) {
                            int adjacentWaterAbove = neighborhoods.countWaterAbove(this.map, r ,c);
                            if (adjacentWaterAbove > 0) {
                                nextMap[r][c] = Consts.WATER;
                            }
                        }
                        break;

                    case Consts.TREE:
                        adjacentWater = neighborhoods.countWater(this.map, r, c);
                        externalWater = neighborhoods.countExternalWater(this.map, r, c);
                        totalWater = adjacentWater + externalWater;

                        if (totalWater > 0) {
                            nextMap[r][c] = Consts.TREE;
                        } else {
                            nextMap[r][c] = Consts.BLANK;
                        }
                        break;

                    case Consts.ANIMAL:
                        adjacentWater = neighborhoods.countWater(this.map, r, c);
                        adjacentTree = neighborhoods.countTrees(this.map, r, c);
                        externalTree = neighborhoods.countExternalTrees(this.map, r, c);
                        externalWater = neighborhoods.countExternalWater(this.map, r, c);

                        totalWater = adjacentWater + externalWater;
                        totalTrees = adjacentTree + externalTree;
                        if (totalWater > 0 && totalTrees > 0) {
                            int newR = r;
                            int newC = c;
                            // en caso de que el animal se mantenga vivo:
                            n = random.nextInt(5);
                            switch (n) {
                                // si sale 0 no se mueve
                                case 0:
                                    break;

                                case 1: // arriba
                                    if (r > 0 && this.map[r - 1][c] != Consts.WATER) {
                                        newR = r - 1;
                                    }
                                    break;
                                case 2: // derecha
                                    if (c < w - 1 && this.map[r][c + 1] != Consts.WATER) {
                                        newC = c + 1;
                                    }
                                    break;
                                case 3: // abajo
                                    if (r < h - 1 && this.map[r + 1][c] != Consts.WATER) {
                                        newR = r + 1;
                                    }
                                    break;
                                case 4: // izquierda
                                    if (c > 0 && this.map[r][c - 1] != Consts.WATER) {
                                        newC = c - 1;
                                    }
                                    break;
                            }
                            //System.out.println("El animal intenta moverse a: " + newR + "," + newC);
                            if (map[newR][newC] == Consts.BLANK || map[newR][newC] == Consts.TREE ) {
                                intentCount[newR][newC]++;
                                intendedR[r][c] = newR;
                                intendedC[r][c] = newC;
                            } else {
                                nextMap[r][c] = Consts.ANIMAL;
                            }
                            // en caso de que el animal muere
                        } else {
                            nextMap[r][c] = Consts.BLANK;
                        }
                        break;

                    case Consts.WATER:
                        nextMap[r][c] = Consts.WATER;
                        break;
                }
            }
        }
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                if (intentCount[r][c] == 1) {
                    nextMap[r][c] = Consts.ANIMAL;
                }
            }
        }

        // verificar los animales que por alguna razon no se movieron
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {

                // si había un animal en el mapa anterior, se mantiene su posicion
                if (map[r][c] == Consts.ANIMAL) {

                    int destR = intendedR[r][c];
                    int destC = intendedC[r][c];

                    boolean tryMove = destR != -1 && destC != -1;

                    // si no intentó moverse, o intentó pero perdió el conflicto
                    if (!tryMove || intentCount[destR][destC] != 1) {

                        // se agrega si no fue sobrescrito por otro animal
                        if (nextMap[r][c] == Consts.BLANK) {
                            nextMap[r][c] = Consts.ANIMAL;
                        }
                    }
                }
            }
        }

        this.map = nextMap;
        generationsRecordStats();
        showMap(this.map);
    }

    // generaciones impares
    private void oddGenerations() {
        int[][] nextMap = new int[h][w];
        Neighborhoods neighborhoods = new Neighborhoods();
        // anillos internos
        int adjacentWater;
        int adjacentTree;
        int adjacentAnimal;

        // anillos externos
        int externalTree;
        int externalWater;

        // suma de los elementos de ambos anillos
        int totalWater;
        int totalTrees;

        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                int currentEntity = this.map[r][c];

                switch (currentEntity) {
                    case Consts.BLANK:
                        // anillos internos
                        adjacentTree = neighborhoods.countTrees(this.map, r, c);
                        adjacentAnimal = neighborhoods.countAnimals(this.map, r, c);
                        adjacentWater = neighborhoods.countWater(this.map, r, c);

                        // anillos externos
                        externalTree = neighborhoods.countExternalTrees(this.map, r, c);
                        externalWater = neighborhoods.countExternalWater(this.map, r, c);

                        // suma de los elementos de ambos anillos
                        totalTrees = externalTree + adjacentTree;
                        totalWater = externalWater + adjacentWater;

                        if (adjacentTree >= 2) {
                            nextMap[r][c] = Consts.TREE;
                        } else if (adjacentAnimal == 2 && totalTrees > 0 && totalWater > 0) {
                            nextMap[r][c] = Consts.ANIMAL;
                        } else if (currentGeneration % 3 == 0) {
                            int adjacentWaterAbove = neighborhoods.countWaterAbove(this.map, r ,c);
                            if (adjacentWaterAbove > 0) {
                                nextMap[r][c] = Consts.WATER;
                            }
                            continue;
                        }
                        break;

                    case Consts.TREE:
                        adjacentWater = neighborhoods.countWater(this.map, r, c);
                        externalWater = neighborhoods.countExternalWater(this.map, r, c);

                        totalWater = adjacentWater + externalWater;
                        if (totalWater > 0) {
                            nextMap[r][c] = Consts.TREE;
                        } else {
                            nextMap[r][c] = Consts.BLANK;
                        }
                        break;

                    case Consts.ANIMAL:
                        adjacentWater = neighborhoods.countWater(this.map, r, c);
                        adjacentTree = neighborhoods.countTrees(this.map, r, c);

                        externalTree = neighborhoods.countExternalTrees(this.map, r, c);
                        externalWater = neighborhoods.countExternalWater(this.map, r, c);

                        totalWater = adjacentWater + externalWater;
                        totalTrees = adjacentTree + externalTree;

                        if (totalWater > 0 && totalTrees > 0) {
                            nextMap[r][c] = Consts.ANIMAL;
                        } else {
                            nextMap[r][c] = Consts.BLANK;
                        }
                        break;

                    case Consts.WATER:
                        nextMap[r][c] = Consts.WATER;
                        break;
                }
            }
        }
        this.map = nextMap;
        generationsRecordStats();
        showMap(this.map);
    }

    // metodos de prueba
    // no se utiliza
    public void showTrees() {
        Neighborhoods neighborhoods = new Neighborhoods();
        for (int row = 0; row < h; row++) {
            for (int col = 0; col < w; col++) {
                int trees = neighborhoods.countTrees(map, row, col);
                System.out.println("Árboles alrededor de (" + row + "," + col + "): " + trees);
            }
        }
    }

    // no se utiliza
    public void showAnimals() {
        Neighborhoods neighborhoods = new Neighborhoods();
        for (int row = 0; row < h; row++) {
            for (int col = 0; col < w; col++) {
                int animals = neighborhoods.countAnimals(map, row, col);
                System.out.println("Animales alrededor de (" + row + "," + col + "): " + animals);
            }
        }
    }

    // no se utiliza
    public void showWater() {
        Neighborhoods neighborhoods = new Neighborhoods();
        for (int row = 0; row < h; row++) {
            for (int col = 0; col < w; col++) {
                int water = neighborhoods.countWater(map, row, col);
                System.out.println("Agua alrededor de (" + row + "," + col + "): " + water);
            }
        }
    }

    private void generationsRecordStats() {
        // registro de los elementos de cada generación
        int totalTInGeneration = 0;
        int totalAInGeneration = 0;
        int totalWInGeneration = 0;
        int totalBInGeneration = 0;

        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                if (map[r][c] == Consts.ANIMAL) {
                    totalAInGeneration++;
                } else if (map[r][c] == Consts.TREE) {
                    totalTInGeneration++;
                } else if (map[r][c] == Consts.WATER) {
                    totalWInGeneration++;
                } else if(map[r][c] == Consts.BLANK) {
                    totalBInGeneration++;
                }
            }
        }
        registers.add(new generationsRecord(
                currentGeneration,
                totalAInGeneration,
                totalTInGeneration,
                totalWInGeneration,
                totalBInGeneration
        ));
    }

    private void generateRegister() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("estadisticas_ecosistema.csv"))) {

            // encabezado
            writer.println("Generacion;Animales;Arboles;Agua;Vacios");

            // por cada generación registrada
            for (generationsRecord r : registers) {
                writer.println(
                        r.generations + ";" + r.animals + ";" + r.trees + ";" + r.water + ";" + r.blank
                );
            }

            System.out.println("Archivo generado correctamente.");

        } catch (IOException e) {
            System.err.println("Error al generar el archivo: " + e.getMessage());
        }
    }

}