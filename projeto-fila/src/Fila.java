public class Fila {
    private int[] elementos;
    private int fim;

    public Fila(int capacidade) {
        elementos = new int[capacidade];
        fim = -1;
    }

    public void enqueue(int valor) {
        fim++;
        elementos[fim] = valor;
    }

    public int dequeue() {
        int valor = elementos[0];
        
        for (int i = 0; i < fim; i++) {
            elementos[i] = elementos[i + 1];
        }
        fim--;
        return valor;
    }

    public int peek() {
        return elementos[0];
    }

    public boolean isEmpty() {
        return fim == -1;
    }
}
