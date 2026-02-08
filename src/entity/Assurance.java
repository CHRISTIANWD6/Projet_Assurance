package entity;

public  class Assurance {

    protected int id;
    protected String nomClient;
    protected String numero;
    protected double montant;
    private static int compteur=0;


    public Assurance(String nomClient,double montant)
      {
          this.nomClient=nomClient;
          this.montant=montant;
          numero=getGenerate();
      }

    public void setId(int id) {
        this.id = id;
    }

    public Assurance() {

    }

    public static void setCompteur(int compteur) {
        Assurance.compteur = compteur;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public String getNomClient() {
        return nomClient;
    }

    public String getNumero() {
        return numero;
    }

    public double getMontant() {
        return montant;
    }

    public int getId() {
        return id;
    }

    private String getGenerate()
      {
         return String.format("ASS%04d",compteur++);
      }
      public  double calculPrime()
      {
          return 0;
      }
      public   String getTypeAssurance(){
        return "assurance";
      }

    public double calculCoutTotal(int a)
    {
        return calculPrime()*a;
    }
    public static int getCompteur()
    {
        return compteur;
    }

    @Override
    public String toString() {
        return "Assurance{" +
                "id='" + id + '\'' +
                "nomClient='" + nomClient + '\'' +
                ", numero='" + numero + '\'' +
                ", montant=" + montant +
                '}';
    }
}
