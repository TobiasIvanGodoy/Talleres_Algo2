package aed;

class Funciones {

/***  Primera parte: Funciones en java ***/

    int cuadrado(int x) {
        int res = x*x;
        return res;
    }

    double distancia(double x, double y) {
        double res = Math.sqrt(x*x+y*y);
        return res;
    }

    boolean esPar(int n) {
        boolean res = (n%2 == 0);
        return res;
    }

    boolean esBisiesto(int n) {
        boolean res = (n%4 == 0 && n%100 != 0) || (n%400 == 0);
        return res;
    }

    int factorialIterativo(int n) {
        int num = n;
        int res = 1;
        while (num != 0) {
            res *= num;
            num -= 1;
        }
        return res;
    }

    int factorialRecursivo(int n) {
        int res = 1;
        if (n != 0) {
            res = n * factorialRecursivo(n-1);
        }
        return res;
    }

    boolean esPrimo(int n) {
        boolean res = true;
        int num = n-1;
        while (num > 1) {
            if (n%num == 0) {
                res = false;
            }
            num -= 1;
        }
        if (n <= 1) {
            res = false;
        }
        return res;
    }

    int sumatoria(int[] numeros) {
        int res = 0;
        for (int x : numeros) {
            res += x;
        }
        return res;
    }

    int busqueda(int[] numeros, int buscado) {
        int res = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscado) {
                res = i;
            }
        }
        return res;
    }

    boolean tienePrimo(int[] numeros) {
        boolean res = false;
        for (int i = 0; i < numeros.length; i++) {
            if (esPrimo(numeros[i])) {
                res = true;
            }
        }
        return res;
    }

    boolean todosPares(int[] numeros) {
        boolean res = true;
        for (int i = 0; i < numeros.length; i++) {
            if (esPar(numeros[i]) != true) {
                res = false;
            }
        }
        return res;
    }

    boolean esPrefijo(String s1, String s2) {
        boolean res = true;
        if (s1.length() > s2.length()) {
            res = false;
        }
        else {
            for (int i = 0; i < s1.length(); i++) {
                if (s1.charAt(i) != s2.charAt(i)) {
                    res = false;
                }
            }
        }
        return res;
    }

    boolean esSufijo(String s1, String s2) {
        String s1Volteado = "";
        String s2Volteado = "";
        for (int i = (s1.length() - 1); i >= 0; i--) {
            s1Volteado += s1.charAt(i);
        }
        for (int i = (s2.length() - 1); i >= 0; i--) {
            s2Volteado += s2.charAt(i);
        }
        return esPrefijo(s1Volteado, s2Volteado);
    }

/***  Segunda parte: Debugging ***/

    boolean xor(boolean a, boolean b) {
        return (a || b) && !(a && b);
    }

    boolean iguales(int[] xs, int[] ys) {
        boolean res = true;
        if (xs.length != ys.length) {
            res = false;
        }
        else {
            for (int i = 0; i < xs.length; i++) {
                if (xs[i] != ys[i]) {
                    res = false;
                }
            }
        }
        
        return res;
    }

    boolean ordenado(int[] xs) {
        boolean res = true;
        if (xs.length > 1) {
            for (int i = 0; i < (xs.length-1); i++) {
                if (xs[i] > xs [i+1]) {
                    res = false;
                }
            }
        }
        return res;
    }

    int maximo(int[] xs) {
        int res = xs[0];
        for (int i = 0; i < xs.length; i++) {
            if (xs[i] > res) {
                res = xs[i];
            }
        }
        return res;
    }

    boolean todosPositivos(int[] xs) {
        boolean res = true;
        for (int x : xs) {
            if (x <= 0) {
                res = false;
            }
        }
        return res;
    }

}
