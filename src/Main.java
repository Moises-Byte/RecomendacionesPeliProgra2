public class Main {
    public static void main(String[] args) {
        Recomendacion rec1 = new Recomendacion("Interestelar");
        Recomendacion rec2 = new RecomendacionPorGenero("Spider-Man", "Animación");
        Recomendacion rec3 = new RecomendacionPopular("Oppenheimer", 1);
        Recomendacion rec4 = new RecomendacionPorEdad("Coco", 10);

        Daschboard menu = new Daschboard();

        menu.mostrarElemento(rec1.mostrar());
        menu.mostrarElemento(rec2.mostrar());
        menu.mostrarElemento(rec3.mostrar());
        menu.mostrarElemento(rec4.mostrar());
    }
}
