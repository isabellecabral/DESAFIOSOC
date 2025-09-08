package br.com.soc.sistema.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.soc.sistema.vo.RelatorioVo;

public class RelatorioDao extends Dao {
	
	public List<RelatorioVo> listarPorPeriodo(RelatorioVo filtro) throws SQLException {

	    List<RelatorioVo> lista = new ArrayList<>();

	    StringBuilder query = new StringBuilder(
	        "SELECT " +
	        "c.data, " +
	        "c.hora, " +
	        "f.rowid AS funcionarioId, " +
	        "f.nm_funcionario AS funcionarioNome, " +
	        "a.rowid AS agendaId, " +
	        "a.nm_agenda AS agendaNome " +
	        "FROM compromisso c " +
	        "JOIN funcionario f ON c.funcionario_id = f.rowid " +
	        "JOIN agenda a ON c.agenda_id = a.rowid " +
	        "WHERE c.data BETWEEN ? AND ? " +
	        "ORDER BY c.data, c.hora"
	    );

	    try (Connection con = getConexao();
	         PreparedStatement ps = con.prepareStatement(query.toString())) {

	        int i = 1;
	        ps.setDate(i++, new java.sql.Date(filtro.getDataInicial().getTime()));
	        ps.setDate(i++, new java.sql.Date(filtro.getDataFinal().getTime()));

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                RelatorioVo r = new RelatorioVo();
	                r.setData(rs.getDate("data"));
	                r.setHora(rs.getString("hora"));
	                r.setFuncionarioId(rs.getString("funcionarioId"));
	                r.setFuncionarioNome(rs.getString("funcionarioNome"));
	                r.setAgendaId(rs.getString("agendaId"));
	                r.setAgendaNome(rs.getString("agendaNome"));
	                lista.add(r);
	            }
	        }
	    }

	    return lista;

	}
}
