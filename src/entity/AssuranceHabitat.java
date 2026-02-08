/*public class AssuranceHabitat extends Assurance {

    private String adresse;
    private double superficie;
    private boolean zoneRisque;

    public AssuranceHabitat(String nomClient, double montant, String adresse, boolean zoneRisque, double superficie) {
        super(nomClient, montant);
        this.adresse = adresse;
        this.zoneRisque = zoneRisque;
        this.superficie = superficie;
    }

    @Override
    public double calculPrime() {
        return montant*(1+superficie/1000) *(zoneRisque? 1.3 : 1.0);
    }

    @Override
    public String getTypeAssurance() {
        return "ASSURANCE HABITATION";
    }

    @Override
    public String toString() {
        return "AssuranceHabitat{" +
                "adresse='" + adresse + '\'' +
                ", superficie=" + superficie +
                ", zoneRisque=" + zoneRisque +
                ", montant=" + montant +
                ", numero='" + numero + '\'' +
                ", nomClient='" + nomClient + '\'' +
                '}';
    }
}

 */
