package avance1;

public class Torneo {

    private int ronda;

    private String regional1;
    private String regional2;
    private String regional3;
    private String regional4;

    private String produccion1;
    private String produccion2;

    private String general;
    private boolean dificil;

    public Torneo() {
        ronda = 0;
        regional1 = "(por definir)";
        regional2 = "(por definir)";
        regional3 = "(por definir)";
        regional4 = "(por definir)";
        produccion1 = "(por definir)";
        produccion2 = "(por definir)";
        general = "(por definir)";
    }

    public void avanzarRonda() {
        if (ronda == 3) {
            return;
        }
        ronda++;
        if (ronda == 1) {
            regional1 = ganador("Valeria", "Christopher");
            regional2 = "Jugador";
            regional3 = ganador("Valeria", "Isabel");
            regional4 = ganador("Andrew", "Daniel");
        } else if (ronda == 2) {
            produccion1 = "Jugador";
            produccion2 = ganador(regional3, regional4);
        } else if (ronda == 3) {
            general = "Jugador";
        }
    }

    private String ganador(String empleado1, String empleado2) {
        if (Math.random() < 0.5) {
            return empleado1;
        }
        return empleado2;
    }

    public int getRonda() {
        return ronda;
    }

    public String puestoJugador() {
        if (ronda == 1) {
            return "Gerente Regional";
        } else if (ronda == 2) {
            return "Gerente Produccion";
        } else if (ronda == 3) {
            return "Gerente General";
        }
        return "Supervisor de produccion";
    }

    public String mostrar() {
        String texto = "";
        texto = texto + "RONDA 1 - Gerente Regional\n";
        texto = texto + "  Valeria vs Christopher  ->  " + regional1 + "\n";
        texto = texto + "  Martina vs Jugador      ->  " + regional2 + "\n";
        texto = texto + "  Valeria vs Isabel       ->  " + regional3 + "\n";
        texto = texto + "  Andrew vs Daniel        ->  " + regional4 + "\n\n";
        texto = texto + "RONDA 2 - Gerente Produccion\n";
        texto = texto + "  " + regional1 + " vs " + regional2 + "  ->  " + produccion1 + "\n";
        texto = texto + "  " + regional3 + " vs " + regional4 + "  ->  " + produccion2 + "\n\n";
        texto = texto + "RONDA 3 - Gerente General\n";
        texto = texto + "  " + produccion1 + " vs " + produccion2 + "  ->  " + general + "\n";
        return texto;
    }
    
    public boolean esDificil(){
        return dificil;
    }

    public void setDificil(boolean dificil) {
        this.dificil = dificil;
    }
    
    
}


