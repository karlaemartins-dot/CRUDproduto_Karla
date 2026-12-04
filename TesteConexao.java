import java.sql.Connection;
import java.sql.DriverManager;

public class TesteConexao {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/empresa_a"; 
        String usuario = "root";
        String senha = "root";

        try (Connection conexao = DriverManager.getConnection(url, usuario, senha)){
            if (conexao.isValid(2)) {
                System.out.println("Conectado ao Banco Empresa_A!!");
            }
        } catch (Exception e) {
            System.out.println("Falha na conexao: " + e.getMessage());

        }
    }
}