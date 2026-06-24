public class Main {
    public static void main(String[] args) {
        // En IntelliJ los valores se deben pasar como argumentos. Los valores iniciales de las variables debe ser de -1 para evitar conflictos en las validaciones.
        int w = -1;
        int h = -1;
        int g = -1;
        int s = -1;
        //int n = -1;
        // El valor inicial de m debe ser "null". Para VSC y pruebas rápidas, se adjunta directamente sobre el código la variable "rnd" o el mapa personalizado si se quiere.
        String m = null;

        for (int i = 0; i < args.length; i++) {
            // separa la letra por un lado y el valor por otro
            String[] parts = args[i].split("=");

            if (parts.length == 2) {
                String key = parts[0];
                String value = parts[1];

                try {
                    if (key.equals("w")) w = Integer.parseInt(value);
                    else if (key.equals("h")) h = Integer.parseInt(value);
                    else if (key.equals("g")) g = Integer.parseInt(value);
                    else if (key.equals("s")) s = Integer.parseInt(value);
                    //else if (key.equals("n")) n = Integer.parseInt(value);
                    else if (key.equals("m")) m = value;
                } catch (NumberFormatException e) {
                    System.out.println("Error: El valor de " + key + " debe ser un número.");
                    // corta el programa si ponen letras en lugar de numeros
                    return;
                }
            }
        }

        // validaciones
        boolean hasError = false;

        // w
        if (w == -1) {
            System.out.println("width = [No presente]"); hasError = true;
        } else if (w != 5 && w != 10 && w != 15 && w != 20 && w != 40 && w != 80) {
            System.out.println("width = [Invalido]"); hasError = true;
        } else {
            System.out.println("width = [" + w + "]");
        }

        // h
        if (h == -1) {
            System.out.println("height = [No presente]"); hasError = true;
        } else if (h != 5 && h != 10 && h != 15 && h != 20 && h != 40) {
            System.out.println("height = [Invalido]"); hasError = true;
        } else {
            System.out.println("height = [" + h + "]");
        }

        // g
        if (g == -1) {
            System.out.println("generations = [No presente]"); hasError = true;
        } else if (g < 0 || g > 1000) {
            System.out.println("generations = [Invalido]"); hasError = true;
        } else {
            System.out.println("generations = [" + g + "]");
        }

        // s
        if (s == -1) {
            System.out.println("speed = [No presente]"); hasError = true;
        } else if (s != 0 && s != 250 && s != 500 && s != 1000 && s != 5000) {
            System.out.println("speed = [Invalido]"); hasError = true;
        } else {
            System.out.println("speed = [" + s + "]");
        }

        // n (no se usa)
        /*if (n == -1) {
            System.out.println("n = [No presente]"); hasError = true;
        } else if (n < 1 || n > 4) {
            System.out.println("n = [Invalido]"); hasError = true;
        } else {
            System.out.println("n = [" + n + "]");
        }*/

        // m
        if (m == null) {
            System.out.println("map = [No presente]"); hasError = true;
        } else {
            System.out.println("map = [" + m + "]");
        }

        if (hasError) {
            return;
        }

        // inicializacion
        Ecosystem ecosystem = new Ecosystem(w, h, g, s, m);
        System.out.println("--- MAPA INICIAL ---");
        ecosystem.showMap(ecosystem.map);

        ecosystem.nextGeneration();
    }
}