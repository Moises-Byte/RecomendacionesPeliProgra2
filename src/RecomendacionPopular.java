public class RecomendacionPopular extends Recomendacion {
    int ranking;
    String[] topPeliculas;

    public RecomendacionPopular(String titulo, int ranking) {
        super(titulo);
        this.ranking = ranking;
        topPeliculas = new String[] {
                "Oppenheimer",
                "Barbie",
                "Super Mario Bros",
                "The Flash",
                "John Wick 4",
                "Fast X",
                "Mission Impossible 7",
                "Spider-Man: Across the Spider-Verse",
                "Elemental",
                "The Little Mermaid"
        };
    }

    @Override
    public String mostrar() {
        String lista = String.join(", ", topPeliculas);
        return titulo + " está en el top " + ranking +
                " de esta semana.\nTop 10 de hoy: " + lista;
    }
}

