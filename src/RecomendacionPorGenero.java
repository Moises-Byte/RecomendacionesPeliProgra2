public class RecomendacionPorGenero extends Recomendacion {
    String genero;
    String[] peliculasGenero;

    public RecomendacionPorGenero(String titulo, String genero) {
        super(titulo);
        this.genero = genero;
        peliculasGenero = new String[] {
                "Avengers: Endgame",
                "The Batman",
                "Dune",
                "Joker",
                "Guardians of the Galaxy",
                "Avatar",
                "Doctor Strange",
                "Shang-Chi",
                "Eternals",
                "Thor: Ragnarok"
        };
    }

    @Override
    public String mostrar() {
        String lista = String.join(", ", peliculasGenero);
        return "¡Si te gusta el género " + genero + ", prueba ver: " + titulo +
                "!\nLista de películas del género: " + lista;
    }
}

