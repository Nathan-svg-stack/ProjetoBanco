package Model;
import Model.Saldo;

public class Saldo {
    private float saldo;
    private int id_usuario;
    public Saldo(float saldo,int id_usuario){
        this.saldo = saldo;
        this.id_usuario = id_usuario;
    }
    public float getSaldo(){
        return saldo;
    }
    public void setSaldo(float saldo){
        this.saldo = saldo;
    }
    public int getId_usuario(){
        return id_usuario;
    }
    public void setId_usuario(int idUsuario){
        this.id_usuario = idUsuario;
    }
}
