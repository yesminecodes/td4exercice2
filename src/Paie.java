public class Paie {
    private Employe[] employes;
    private int nbEmploye;
    public Paie(int capacite){
        this.employes = new Employe[capacite];
        this.nbEmploye=0;
    }
    public void ajouterEmploye(Employe e){
        if (nbEmploye>=employes.length){
            System.out.println("Erreur");
        }
        else{
            employes[nbEmploye] = e;
            nbEmploye++;
        }
    }
    public String toString(int i){
        return (employes[i].getNom() + " gagne " + employes[i].calculSalaire() + " D");
    }
    public void afficherSalaires(){
        for (int i = 0; i < nbEmploye; i++){
            System.out.println(toString(i));
        }
    }
    public static void main(String[] args) {
        Paie p = new Paie(10);

        EmployeOrdinaire e1= new EmployeOrdinaire("yesmine");
        e1.setInfosSalaire(90,3.5);

        EmployeResponsable e2= new EmployeResponsable("adem",90,4);

        Commerciaux c1= new Commerciaux("ahmed",500,100);
        Commerciaux c2= new Commerciaux("yassine",500,200);
        Commerciaux c3= new Commerciaux("mouhamed",500,3000);

        p.ajouterEmploye(e1);
        p.ajouterEmploye(e2);
        p.ajouterEmploye(c1);
        p.ajouterEmploye(c2);
        p.ajouterEmploye(c3);

        p.afficherSalaires();
    }
}
