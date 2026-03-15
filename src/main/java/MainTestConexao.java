import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MainTestConexao {
    public static void main(String[] args) {
        System.out.println("Testando a conexão com o Banco de Dados...");
        Connection connection=ConnectionFactory.getConnection();
        if(connection!=null){
            System.out.println("Conexão estabelecida com sucesso!");
        }
        String sql="insert into produtos (nome, categoria, preco, estoque) values (?, ?, ?, ?)";
        try {
            PreparedStatement stmt=connection.prepareStatement(sql);
            stmt.setString(1, "Mouse Gamer");
            stmt.setString(2, "Periféricos");
            stmt.setDouble(3, 550.0);
            stmt.setInt(4, 10);
            stmt.executeUpdate();
            System.out.println("Produto inserido com sucesso!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
