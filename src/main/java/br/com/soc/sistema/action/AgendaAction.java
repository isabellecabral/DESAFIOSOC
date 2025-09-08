package br.com.soc.sistema.action;

import java.util.ArrayList;
import java.util.List;

import com.opensymphony.xwork2.ActionContext;

import br.com.soc.sistema.business.AgendaBusiness;
import br.com.soc.sistema.exception.BusinessException;
import br.com.soc.sistema.infra.Action;
import br.com.soc.sistema.vo.AgendaVo;

public class AgendaAction extends Action{
	private List <AgendaVo> agendas = new ArrayList<>();
	private AgendaBusiness business = new AgendaBusiness();
	private AgendaVo agendaVo = new AgendaVo();
	
	
	public String todos() {
		agendas.addAll(business.trazerTodasAgendas());
		return SUCCESS;
	}
	
	public String novo() {
		
		agendaVo = new AgendaVo();
		agendas = business.trazerTodasAgendas();
		return INPUT;
	}
	
	
	public String salvar() {
		try {
		    	business.salvarAgenda(agendaVo);
		    }catch(BusinessException e) {
		    	addActionError("Erro ao salvar compromisso: " + e.getMessage());
				agendas=business.trazerTodasAgendas();
				agendaVo.setRowid(null);
		        return INPUT;
		    }   
			agendas=business.trazerTodasAgendas();
		    return REDIRECT;
	}
	
	
	public String editar() {
		if(agendaVo.getRowid() != null) {	
			agendaVo = business.buscarAgendaPor(agendaVo.getRowid());
		}
		else{
			agendaVo = new AgendaVo();
		}
		agendas = business.trazerTodasAgendas();
		return INPUT;
	}
	
	
	public String atualizar() {

	    try {
	        business.atualizarAgenda(agendaVo);
	    } catch (BusinessException e) {
	        addActionError("Erro ao atualizar agenda: " + e.getMessage());
			agendas = business.trazerTodasAgendas();
	        return INPUT;
	    }
		agendas = business.trazerTodasAgendas();
	    return REDIRECT; 
	}
	
	
	public String excluir() {
		
		try {
	        business.excluirAgenda(agendaVo);
	        ActionContext.getContext().getSession().put("successMessage", "Agenda excluída com sucesso!");

		}catch(BusinessException e){
	        ActionContext.getContext().getSession().put("errorMessage", "Erro ao excluir Agenda: " + e.getMessage());
			agendas = business.trazerTodasAgendas();
		}
		agendas = business.trazerTodasAgendas();
        return REDIRECT;
	}
	
	// GETTERS E SETTERS ---------------------------------------------------
    
	public List<AgendaVo> getAgendas() {
        return agendas;
    }

    public void setAgendas(List<AgendaVo> agendas) {
        this.agendas = agendas;
    }

    public AgendaVo getAgendaVo() {
        return agendaVo;
    }

    public void setAgendaVo(AgendaVo agendaVo) {
        this.agendaVo = agendaVo;
    }
}
