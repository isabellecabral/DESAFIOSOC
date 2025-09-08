package br.com.soc.sistema.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import br.com.soc.sistema.exception.BusinessException;
import br.com.soc.sistema.vo.AgendaVo;

public class AgendaDao extends Dao{

	//MÉTODO PARA INSERIR NOVAS AGENDAS
	
	public void insertAgenda(AgendaVo agendaVo) {
		StringBuilder query = new StringBuilder("INSERT INTO agenda (nm_agenda,periodo_disponivel) values (?,?)");
		try(
			Connection con = getConexao();
			PreparedStatement  ps = con.prepareStatement(query.toString())){
			
			int i=1;
			ps.setString(i++, agendaVo.getNome());
			ps.setString(i++, agendaVo.getPeriodoDisponivel());

			ps.executeUpdate();
		}catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	//MÉTODO PARA DAR SELECT NAS AGENDAS, depois ver se cabe um * no Select
	
	public List<AgendaVo> findAllAgendas() {
		StringBuilder query = new StringBuilder("SELECT rowid id, nm_agenda nome, periodo_disponivel periodo FROM agenda");
		 try(
            Connection con = getConexao();
            PreparedStatement ps = con.prepareStatement(query.toString());
            ResultSet rs = ps.executeQuery()) {
            
	 		AgendaVo vo = null;
            List<AgendaVo> agendas = new ArrayList<>();
            while (rs.next()) {
            	vo=new AgendaVo();
                vo.setRowid(rs.getString("id"));
                vo.setNome(rs.getString("nome"));
                vo.setPeriodoDisponivel(rs.getString("periodo"));
                agendas.add(vo);
            }
            return agendas;
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return Collections.emptyList();
	}
	
	
	//FAZER SELECT A PARTIR DO NOME DA AGENDA
	
	public List<AgendaVo> findAllByName(String nome){
		 StringBuilder query = new StringBuilder("SELECT rowid id, nm_agenda nome, periodo_disponivel periodo FROM agenda ")
                 .append("WHERE lower(nm_agenda) like lower(?)");
		 
		 try(Connection con = getConexao();
            PreparedStatement ps = con.prepareStatement(query.toString())) {
		            
            ps.setString(1, "%"+nome+"%");
            
            try(ResultSet rs = ps.executeQuery()){
            	AgendaVo vo = null;
                List<AgendaVo> agendas = new ArrayList<>();
                
                while (rs.next()) {
                    vo = new AgendaVo();
                    vo.setRowid(rs.getString("id"));
                    vo.setNome(rs.getString("nome"));
                    vo.setPeriodoDisponivel(rs.getString("periodo"));
                    agendas.add(vo);
                }
                return agendas;
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return Collections.emptyList();
	}
	
	
	//FAZER SELECT A PARTIR DO CÓDIGO
	
	public AgendaVo findByCodigo(Integer codigo){
        StringBuilder query = new StringBuilder("SELECT rowid id, nm_agenda nome, periodo_disponivel periodo FROM agenda ")
                                .append("WHERE rowid = ?");
        
        try(Connection con = getConexao();
            PreparedStatement ps = con.prepareStatement(query.toString())) {
            
            ps.setInt(1, codigo);
            
            try(ResultSet rs = ps.executeQuery()){
                AgendaVo vo = null;
                
                while (rs.next()) {
                    vo = new AgendaVo();
                    vo.setRowid(rs.getString("id"));
                    vo.setNome(rs.getString("nome"));
                    vo.setPeriodoDisponivel(rs.getString("periodo"));
                }
                return vo;
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
	
	
	//FAZER UPDATE
	
	
	public void updateAgenda(AgendaVo agendaVo) throws Exception {
		StringBuilder query = new StringBuilder("UPDATE agenda SET nm_agenda = ?, periodo_disponivel = ? WHERE rowid = ?");
        try(
            Connection con = getConexao();
            PreparedStatement ps = con.prepareStatement(query.toString())) {
            
            int i=1;
            ps.setString(i++, agendaVo.getNome());
            ps.setString(i++, agendaVo.getPeriodoDisponivel());
            ps.setInt(i++, Integer.parseInt(agendaVo.getRowid()));
            ps.executeUpdate();
        }catch (Exception e) {
            e.printStackTrace();
            throw e;
        }

	}
	
	//DELETAR AGENDA -> IMPLEMENTAR LÓGICA DE NÃO PERMITIR APAGAR SE TIVER COMPROMISSO NO FUTURO
	
	 public void deleteAgenda(AgendaVo agendaVo) {

		 
	        StringBuilder query = new StringBuilder("DELETE FROM agenda WHERE rowid = ?");
	        try(
	            Connection con = getConexao();
	            PreparedStatement ps = con.prepareStatement(query.toString())) {
	            
	            ps.setInt(1, Integer.parseInt(agendaVo.getRowid()));
	            ps.executeUpdate();
	        } catch (NumberFormatException e) {
	            throw new BusinessException("Código da agenda inválido");
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
  
	 
	 public int contarCompromissosPorAgenda(String rowid) {
	        StringBuilder query = new StringBuilder("SELECT COUNT(*) FROM compromisso WHERE agenda_id = ?");
	        try (Connection con = getConexao();
	             PreparedStatement ps = con.prepareStatement(query.toString()))
	        {
	           ps.setInt(1, Integer.parseInt(rowid));
	           try (ResultSet rs = ps.executeQuery()) 
	           {
	               if(rs.next()) 
	               {
	                   return rs.getInt(1);
	               }
	           }
	        }catch(SQLException e) {
	            throw new BusinessException("Erro ao contar compromissos da agenda");
	        }
	        return 0;
	 }
}
