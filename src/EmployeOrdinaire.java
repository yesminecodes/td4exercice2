public class EmployeOrdinaire extends Employe {
    private int nombreheure;
    private double tarif;
    public EmployeOrdinaire(String nom) {
        super(nom);
    }
    public EmployeOrdinaire(String nom,int nombreheure, double tarif) {
        super(nom);
        this.nombreheure = nombreheure;
        this.tarif = tarif;
    }
    public void setInfosSalaire(int nombreheure, double tarif) {
        this.nombreheure = nombreheure;
        this.tarif = tarif;
    }
    public double calculSalaire() {
        double salaire = ((39*tarif)+((nombreheure-39)*tarif*1.3));
        return salaire;
    }
}
