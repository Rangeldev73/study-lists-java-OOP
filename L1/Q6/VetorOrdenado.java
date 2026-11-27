package L1.Q6;

public class VetorOrdenado {
     private int size;
    private String[] data;

    public VetorOrdenado(int capacity) {
        this.size = 0;
        this.data = new String[capacity > 0 ? capacity : 1];
    }

    public void insert(String par) {
        if(size==this.data.length) {
            String[] newVector = new String[this.data.length*2];
            for(int i=0;i<size;i++) newVector[i] = this.data[i];
            this.data = newVector;
        }
        int i = this.size-1;
        while(i>=0&&this.data[i].compareToIgnoreCase(par)>0) {
            this.data[i+1] = this.data[i];
            i--;
        }
        this.data[i + 1] = par;
        this.size++;
    }

    public String get(int position) {
        if(position<0||position>=size) return null;
        return this.data[position];
    }

    public int size() {return size;}

    public VetorOrdenado merge(VetorOrdenado another) {
        VetorOrdenado v3 = new VetorOrdenado(this.size+another.size);
        int i = 0, j = 0;
        while(i<this.size&&j<another.size) {
            if(this.data[i].compareToIgnoreCase(another.data[j])<0) {
                v3.data[v3.size++] = this.data[i++];
            }
            else {
                v3.data[v3.size++] = another.data[j++];
            }
        }

        while(i<this.size) v3.data[v3.size++] = this.data[i++];
        while(j<another.size) v3.data[v3.size++] = another.data[j++];

        return v3;
    }
}
