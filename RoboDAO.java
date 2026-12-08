import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class RoboDAO {

    public static boolean SIMULAR_FALHA_NO_COMBATE = false;

    private static final String SQL_UPDATE =
        "UPDATE robo SET energiaAtual = ?, vitorias = ?, derrotas = ?, empates = ?, pontos = ? WHERE id = ?";

    public void inserir(Robo r) throws Exception {
        String sql = "INSERT INTO robo (id, nome, ataque, defesa, energiaAtual, vitorias, derrotas, empates, pontos, tipo) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, r.getId());
            ps.setString(2, r.getNome());
            ps.setInt(3, r.getAtaque());
            ps.setInt(4, r.getDefesa());
            ps.setInt(5, r.getEnergiaAtual());
            ps.setInt(6, r.getVitorias());
            ps.setInt(7, r.getDerrotas());
            ps.setInt(8, r.getEmpates());
            ps.setInt(9, r.getPontos());
            ps.setString(10, r.getTipo());  
            ps.executeUpdate();
        }
    }

    public Robo buscarPorId(int id) throws Exception {
        try (Connection conn = Conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM robo WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return montarRobo(rs);
                }
                return null;
            }
        }
    }

    public ArrayList<Robo> listarTodos() throws Exception {
        ArrayList<Robo> robos = new ArrayList<>();
        try (Connection conn = Conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM robo ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                robos.add(montarRobo(rs));
            }
        }
        return robos;
    }

    private Robo montarRobo(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nome = rs.getString("nome");
        int ataque = rs.getInt("ataque");
        int defesa = rs.getInt("defesa");
        int energia = rs.getInt("energiaAtual");
        int vitorias = rs.getInt("vitorias");
        int derrotas = rs.getInt("derrotas");
        int empates = rs.getInt("empates");
        int pontos = rs.getInt("pontos");
        String tipo = rs.getString("tipo");

        switch (tipo) {
            case "Ofensivo":
                return new RoboOfensivo(id, nome, ataque, defesa, energia, vitorias, derrotas, empates, pontos);
            case "Defensivo":
                return new RoboDefensivo(id, nome, ataque, defesa, energia, vitorias, derrotas, empates, pontos);
            case "Equilibrado":
                return new RoboEquilibrado(id, nome, ataque, defesa, energia, vitorias, derrotas, empates, pontos);
            default:
                throw new SQLException("Tipo de robô desconhecido no banco: " + tipo);
        }
    }

    private void preencherUpdate(PreparedStatement ps, Robo r) throws SQLException {
        ps.setInt(1, r.getEnergiaAtual());
        ps.setInt(2, r.getVitorias());
        ps.setInt(3, r.getDerrotas());
        ps.setInt(4, r.getEmpates());
        ps.setInt(5, r.getPontos());
        ps.setInt(6, r.getId());
    }

    public void atualizar(Robo r) throws Exception {
        try (Connection conn = Conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
            preencherUpdate(ps, r);
            if (ps.executeUpdate() == 0) {
                throw new Exception("Robô " + r.getId() + " não encontrado no banco.");
            }
        }
    }

    public void atualizarCombate(Robo r1, Robo r2) throws Exception {
        try (Connection conn = Conexao.getConnection()) {
            conn.setAutoCommit(false);   // começa a transação
            try (PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
                preencherUpdate(ps, r1);
                ps.executeUpdate();

                if (SIMULAR_FALHA_NO_COMBATE) {
                    throw new SQLException("Falha simulada depois de gravar o primeiro robô");
                }

                preencherUpdate(ps, r2);
                ps.executeUpdate();

                conn.commit();          
            } catch (Exception e) {
                conn.rollback();         
                throw new Exception("Falha ao gravar o combate, nada foi salvo. Motivo: " + e.getMessage());
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public void excluir(int id) throws Exception {
        try (Connection conn = Conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM robo WHERE id = ?")) {
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) {
                throw new Exception("Robô " + id + " não encontrado no banco.");
            }
        }
    }
}
