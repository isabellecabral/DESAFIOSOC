package br.com.soc.sistema.action;

import java.util.ArrayList;
import java.util.List;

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
		if(agendaVo.getNome() == null|| agendaVo.getNome().isEmpty()) 
		{
	        addActionError("O nome da agenda é obrigatório.");
			agendaVo.setRowid(null);
			return INPUT;
		}
		
        try {
            business.salvarAgenda(agendaVo);
        }catch(BusinessException e) {
        	agendaVo.setRowid(null);
        	 addActionError("Erro ao salvar compromisso: " + e.getMessage());
             return INPUT;
        }   
        return REDIRECT;
	}
	
	
	public String editar() {
		if(agendaVo.getRowid() == null)
			return REDIRECT;
		agendaVo = business.buscarAgendaPor(agendaVo.getRowid());
		return INPUT;
	}
	
	/*
	public String atualizar() {
		
		System.out.println("Agenda.rowid: " + agendaVo.getRowid());
		System.out.println("Agenda.nome: " + agendaVo.getNome());
		if(agendaVo.getRowid() ==null)
			return REDIRECT;
		business.atualizarAgenda(agendaVo);
		return REDIRECT;
	}*/
	
	public String atualizar() {
	    System.out.println("Agenda.rowid: " + agendaVo.getRowid());
	    System.out.println("Agenda.nome: " + agendaVo.getNome());

	    if (agendaVo.getNome() == null || agendaVo.getNome().trim().isEmpty()) {
	        addActionError("O nome da agenda é obrigatório.");
	        return INPUT;
	    }

	    if (agendaVo.getPeriodoDisponivel() == null || agendaVo.getPeriodoDisponivel().trim().isEmpty()) {
	        addActionError("O período (manhã/tarde/noite) é obrigatório.");
	        return INPUT;
	    }

	    try {
	        business.atualizarAgenda(agendaVo);
	    } catch (BusinessException e) {
	        addActionError("Erro ao atualizar agenda: " + e.getMessage());
	        return INPUT;
	    }

	    return REDIRECT; 
	}
	
	
	public String excluir() {
		

		if(agendaVo.getRowid() == null)
            return REDIRECT;

        // IMPLEMENTAR VALIDAÇÃO DE COMPROMISSOS
        business.excluirAgenda(agendaVo);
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
