package L1.Q5;

public class Vetor {

    private int size;
    private String[] data;

    public Vetor(int capacity) {
        this.size = 0;
        this.data = new String[capacity > 0 ? capacity : 1];
    }

    public void insert(String par) {
        if(size==this.data.length) {
            String[] newVector = new String[this.data.length*2];
            for(int i=0;i<size;i++) newVector[i] = this.data[i];
            this.data = newVector;
        }
        this.data[size] = par;
        this.size++;
    }

    public String get(int position) {
        if(position<0||position>=size) return null;
        return this.data[position];
    }

    public int size() {return size;}
}
