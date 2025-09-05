package br.com.soc.sistema.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import br.com.soc.sistema.exception.BusinessException;
import br.com.soc.sistema.vo.CompromissoVo;

public class CompromissoDao extends Dao {

	public void insertCompromisso(CompromissoVo compromissoVo){
		StringBuilder query = new StringBuilder("INSERT INTO compromisso (agenda_id, funcionario_id, descricao, data, hora) VALUES (?,?,?,?,?)");
		
		try (Connection con = getConexao();
	             PreparedStatement ps = con.prepareStatement(query.toString())){
			
			int i =1;
			
			ps.setInt(i++, Integer.parseInt(compromissoVo.getAgendaId()));
            ps.setInt(i++, Integer.parseInt(compromissoVo.getFuncionarioId()));
            ps.setString(i++, compromissoVo.getDescricao());
            ps.setObject(i++, compromissoVo.getData());	
            ps.setString(i++, compromissoVo.getHora());
            ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
			throw new BusinessException("Não foi possível inserir o compromisso");
		}
	}
	
	public List<CompromissoVo> findAllCompromissos(){
		 StringBuilder query = new StringBuilder(
		            "SELECT c.rowid id, c.descricao, c.data, c.hora, " +
		            "a.nm_agenda agendaNome, f.nm_funcionario funcionarioNome, " +
		            "c.agenda_id, c.funcionario_id " +
		            "FROM compromisso c " +
		            "JOIN agenda a ON c.agenda_id = a.rowid " +
		            "JOIN funcionario f ON c.funcionario_id = f.rowid"
		        );
		 
		 try(Connection con = getConexao();
			PreparedStatement ps = con.prepareStatement(query.toString());
			ResultSet rs = ps.executeQuery()){
			
			 CompromissoVo vo = null;
			 List<CompromissoVo> compromissos = new ArrayList<>();
			 
			 while(rs.next()) {
				 vo = new CompromissoVo();
				 vo.setRowid(rs.getString("id"));
	                vo.setDescricao(rs.getString("descricao"));
	                vo.setData(rs.getString("data"));
	                vo.setHora(rs.getString("hora"));
	                vo.setAgendaId(rs.getString("agenda_id"));
	                vo.setFuncionarioId(rs.getString("funcionario_id"));
	                
	                compromissos.add(vo);
			 }
			 return compromissos;
			 
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }
		 
		 return Collections.emptyList();
	}
	
// ANALISAR --------------------------------------------------------------------------------------------------
	
	   public CompromissoVo findByCodigo(Integer codigo) {
	        StringBuilder query = new StringBuilder(
	            "SELECT rowid, agenda_id, funcionario_id, descricao, data, hora FROM compromisso WHERE rowid = ?"
	        );
	        try (
	            Connection con = getConexao();
	            PreparedStatement ps = con.prepareStatement(query.toString())
	        ) {
	            ps.setInt(1, codigo);
	            try (ResultSet rs = ps.executeQuery()) {
	                CompromissoVo vo = null;
	                while (rs.next()) {
	                    vo = new CompromissoVo();
	                    vo.setRowid(rs.getString("rowid"));
	                    vo.setAgendaId(rs.getString("agenda_id"));
	                    vo.setFuncionarioId(rs.getString("funcionario_id"));
	                    vo.setDescricao(rs.getString("descricao"));
	                    vo.setData(rs.getString("data"));
	                    vo.setHora(rs.getString("hora"));
	                }
	                return vo;
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return null;
	    }
// FIM DA ANALISE --------------------------------------------------------------------------------------------------

	   
	   public void updateCompromisso(CompromissoVo compromissoVo) {
		   StringBuilder query = new StringBuilder("UPDATE compromisso SET agenda_id = ?, funcionario_id = ?, descricao = ?, data = ?, hora = ? WHERE rowid = ?");
		   try ( 
				   Connection con = getConexao();
				   PreparedStatement ps = con.prepareStatement(query.toString());
				){
			   int i = 1;
			   ps.setInt(i++, Integer.parseInt(compromissoVo.getAgendaId()));
			   ps.setInt(i++, Integer.parseInt(compromissoVo.getFuncionarioId()));
			   ps.setString(i++, compromissoVo.getDescricao());
			   ps.setString(i++, compromissoVo.getData());
	            ps.setString(i++, compromissoVo.getHora());
			   ps.setInt(i++, Integer.parseInt(compromissoVo.getRowid()));
			   ps.executeUpdate();
		   }catch(Exception e){
			   e.getStackTrace();
			   throw new BusinessException("Não foi possível atualizar o compromisso");

		   }
	   }
	   
	   
	   public void deleteCompromisso(CompromissoVo compromissoVo) {
		   StringBuilder query = new StringBuilder("DELETE FROM compromisso WHERE rowid = ?");
		   
		   try (
				 Connection con = getConexao();
				 PreparedStatement ps = con.prepareStatement(query.toString())
				){
			   
			   ps.setInt(1, Integer.parseInt(compromissoVo.getRowid()));
			   ps.executeUpdate();
		   }catch(NumberFormatException e) {
			   throw new BusinessException ("Código do Compromisso Inválido");
		   }catch(SQLException e) {
			   e.printStackTrace();
		   }
	   }
	
}
