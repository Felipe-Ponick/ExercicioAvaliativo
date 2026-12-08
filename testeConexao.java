import java.sql.Connection;

public class testeConexao {
 
    public static void main(String[] args) {
        try {
            Connection conn = Conexao.getConnection();
            System.out.println("Conexão realizada com sucesso!");
            Conexao.closeConnect();
 
        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

}

 