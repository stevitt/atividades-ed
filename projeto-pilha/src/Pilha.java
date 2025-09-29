public class Pilha {
    private int[] elementos;
    private int topo;

    public Pilha(int capacidade) {
        elementos = new int[capacidade];
        topo = -1;
    }

    public void push(int valor) {
        topo++;
        elementos[topo] = valor;
    }

    public int pop() {
        int valor = elementos[topo];
        topo--;
        return valor;
    }

    public int peek() {
        return elementos[topo];
    }

    public boolean isEmpty() {
        return topo == -1;
    }
}
