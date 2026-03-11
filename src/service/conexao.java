package service;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
public class conexao {

    public class Conexao {
        public static Connection conectar() throws SQLException {
            Properties props = new Properties();
            try {
                props.load(new FileInputStream(".env"));
            } catch (Exception e) {
                throw new RuntimeException("Arquivo .env nao encontrado: " + e.getMessage());
            }
           // copiei e colei isso aqui ent nao conta
            String url  = props.getProperty("DB_URL");
            String user = props.getProperty("DB_USER");
            String pass = props.getProperty("DB_PASSWORD");
            return DriverManager.getConnection(url, user, pass);
        }
    }
}
