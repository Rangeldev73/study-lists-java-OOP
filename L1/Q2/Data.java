package L1.Q2;

public class Data {

    private static final String[] MESES_EXTENSO = {
        "JANEIRO","FEVEREIRO","MARÇO",
        "ABRIL","MAIO","JUNHO",
        "JULHO","AGOSTO","SETEMBRO",
        "OUTUBRO","NOVEMBRO","DEZEMBRO"
    };

    private int dia;
    private int mes;
    private int ano;

    public Data(int d, int m, int a) {
        if(isDateValid(d, m, a)) {
            this.dia = d;
            this.mes = m;
            this.ano = a;
        } else {
            this.dia = 1;
            this.mes = 1;
            this.ano = 1;
        }
    }

    private boolean isDateValid(int d, int m, int a) {
        if(a<1||m<1||m>12||d<1||d>31) return false;
        int[] diasNoMes = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if((a % 4 == 0 && a % 100 != 0) || (a % 400 == 0)) diasNoMes[1] = 29;
        return d<=diasNoMes[m-1];
    }

    public int compara(Data cd) {
        if(this.ano!=cd.getAno()) return this.ano>cd.getAno() ? 1:-1;
        if(this.mes!=cd.getMes()) return this.mes>cd.getMes() ? 1:-1;
        if(this.dia!=cd.getDia()) return this.dia>cd.getDia() ? 1:-1;
        return 0;
    }

    public int getDia() {return this.dia;}
    public int getMes() {return this.mes;}
    public String getMesExtenso() {return MESES_EXTENSO[mes-1];}
    public int getAno() {return this.ano;}
    public boolean isBissexto() {return (this.ano%4==0&&this.ano%100!=0) || this.ano%400==0;}
    @Override
    public Data clone() {return new Data(this.dia, this.mes, this.ano);}
    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", this.dia, this.mes, this.ano);
    }

}
