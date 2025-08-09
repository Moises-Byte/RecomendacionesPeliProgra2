public class RecomendacionPorEdad extends Recomendacion {
    int edad;
    String[] peliculasPorEdad;

    public RecomendacionPorEdad(String titulo, int edad) {
        super(titulo);
        this.edad = edad;
        peliculasPorEdad = new String[] {
                "Toy Story",
                "Coco",
                "Frozen",
                "Encanto",
                "Luca",
                "Turning Red",
                "Lightyear",
                "Zootopia",
                "Moana",
                "Raya y el último dragón"
        };
    }

    @Override
    public String mostrar() {
        String lista = String.join(", ", peliculasPorEdad);
        return "Recomendación para edad " + edad + " años: " + titulo +
                "\nLista de películas para esta edad: " + lista;
    }
}

