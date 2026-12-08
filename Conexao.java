import java.sql.Connection;
import java.sql.DriverManager;
 
public abstract class Conexao {
 
    private static Connection conn;
 
    public static Connection getConnection() throws Exception {
        try {
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/AtividadeJackson",
                    "root",
                    ""
                );
            }
 
            return conn;
 
        } catch (Exception e) {
            throw new Exception("Conexão falhou: " + e.getMessage());
        }
    }
 
    public static void closeConnect() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (Exception e) {
            System.out.println("[LOG] Erro ao encerrar conexão.");
        }
    }
}
 
 