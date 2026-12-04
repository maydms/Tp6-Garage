package garages;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Stationement {
    private final Voiture vehiculeRecu;
    private final Garage garageVisite;
    private final Date entree = new Date();
    private Date sortie;

    public Stationement(Voiture vehiculeRecu, Garage garageVisite) {
        this.vehiculeRecu = vehiculeRecu;
        this.garageVisite = garageVisite;
    }

    public Voiture getVehiculeRecu() {
        return vehiculeRecu;
    }

    public Garage getGarageVisite() {
        return garageVisite;
    }

    public Date getEntree() {
        return entree;
    }

    public Date getSortie() {
        return sortie;
    }

    /**
	 * Termine le stationnement en enregistre la date de fin.
	 */
    public void terminer() {
		sortie = new Date();
	}

    public boolean estEnCours() {
        return sortie == null;
    }

    @Override
	public String toString() {
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyy");
		return String.format("Stationnement{ entree=%s, %s }",
				dateFormat.format(entree),
				estEnCours() ? "en cours" : "sortie=" + dateFormat.format(sortie));
	}





    
}
