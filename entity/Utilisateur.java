package entity;


public class Utilisateur {

    private int    id;
    private String identifiant;
    private String motDePasse;
    private String role;

    public Utilisateur(int id, String identifiant, String motDePasse, String role) {
        this.id          = id;
        this.identifiant = identifiant;
        this.motDePasse  = motDePasse;
        this.role        = role;
    }

    public int    getId()          { return id; }
    public String getIdentifiant() { return identifiant; }
    public String getMotDePasse()  { return motDePasse; }
    public String getRole()        { return role; }

    public void setId(int id)              { this.id = id; }
    public void setIdentifiant(String v)   { this.identifiant = v; }
    public void setMotDePasse(String v)    { this.motDePasse = v; }
    public void setRole(String v)          { this.role = v; }
}
