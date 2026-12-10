public class Ninja {
    private String nome;
    private String aldeia;
    private int nivel;

    public Ninja(String nome, String aldeia, int nivel) {
        this.nome = nome;
        this.aldeia = aldeia;
        this.nivel = nivel;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAldeia() {
        return aldeia;
    }

    public void setAldeia(String aldeia) {
        this.aldeia = aldeia;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    @Override
    public String toString() {
        return "Ninja: " + nome + " | Aldeia: " + aldeia + " | Nível: " + nivel;
    }
}