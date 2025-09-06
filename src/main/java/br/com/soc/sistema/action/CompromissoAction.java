package br.com.soc.sistema.action;

import java.util.ArrayList;
import java.util.List;

import br.com.soc.sistema.business.AgendaBusiness;
import br.com.soc.sistema.business.CompromissoBusiness;
import br.com.soc.sistema.business.FuncionarioBusiness;
import br.com.soc.sistema.exception.BusinessException;
import br.com.soc.sistema.infra.Action;
import br.com.soc.sistema.vo.AgendaVo;
import br.com.soc.sistema.vo.CompromissoVo;
import br.com.soc.sistema.vo.FuncionarioVo;

//ARRUMAR VALIDAÇÃO DUPLICADA EM ATUALIZAR E NOVO

public class CompromissoAction extends Action{

	CompromissoVo compromissoVo = new CompromissoVo();
	private List <CompromissoVo> compromissos = new ArrayList<>();
	private List <AgendaVo> agendas = new ArrayList<>();
	private List <FuncionarioVo> funcionarios = new ArrayList<>();
	
	private CompromissoBusiness business = new CompromissoBusiness();
	private AgendaBusiness agendaBusiness = new AgendaBusiness();
	private FuncionarioBusiness funcionarioBusiness = new FuncionarioBusiness();
	
	
	
	
	public String todos() {
		//evita duplicação de código ao invés do addAll.
		compromissos = business.trazerTodosOsCompromissos();
		agendas = agendaBusiness.trazerTodasAgendas();
	    funcionarios = funcionarioBusiness.trazerTodosOsFuncionarios();
		return SUCCESS;
	}
	
	public String novo() {
		
		carregarListas();
		
        if(!validarCompromissos()) {
        	compromissoVo.setRowid(null);
        	return INPUT;
        }
        
        try {
            business.salvarCompromisso(compromissoVo);
        }catch(BusinessException e) {
        	compromissoVo.setRowid(null);
        	 addActionError("Erro ao salvar compromisso: " + e.getMessage());
             return INPUT;
        }    
    
        return REDIRECT;
	}
	
	
	
	 public String editar() {
		 
	 	carregarListas();
        if (compromissoVo.getRowid() == null)
            return REDIRECT;

        compromissoVo = business.buscarCompromissoPor(compromissoVo.getRowid());
        return INPUT;
    }
	 
	 
	 public String atualizar() {
		 	 
		carregarListas();
		 
		if(!validarCompromissos()) {
			return INPUT;
		}
        
        try {
            business.atualizarCompromisso(compromissoVo);
        } catch (BusinessException e) {
            addActionError("Erro ao atualizar compromisso: " + e.getMessage());
            return INPUT;
        }

        return REDIRECT;
	 }
	 
	 public String excluir() {
		 try {
	            business.excluirCompromisso(compromissoVo);
	        } catch (BusinessException e) {
	            addActionError("Erro ao excluir compromisso: " + e.getMessage());
	            return INPUT;
	        }
			 return REDIRECT;
	    
	 }
	 
	//VALIDAÇÕES -------------------------------------------------------------------------------------------------------------
	 
	 private void carregarListas() {
		    agendas = agendaBusiness.trazerTodasAgendas();
		    funcionarios = funcionarioBusiness.trazerTodosOsFuncionarios();
	}
	 
	 private boolean validarCompromissos() {
		 boolean valido = true;
		 
		 if(compromissoVo.getFuncionarioId() == null || compromissoVo.getFuncionarioId().trim().isEmpty()) {
			addActionError("O funcionário responsável é obrigatório.");
			valido = false;
		 }else {
			 try {
	                funcionarioBusiness.buscarFuncionarioPor(compromissoVo.getFuncionarioId());
			 }catch (BusinessException e) {
	                addActionError("Funcionário não existe.");
	                valido = false;
	            }
		 }
		 if (compromissoVo.getAgendaId() == null || compromissoVo.getAgendaId().trim().isEmpty()) {
	            addActionError("A agenda é obrigatória.");
	            valido = false;
	        } else {
	            try {
	                agendaBusiness.buscarAgendaPor(compromissoVo.getAgendaId());
	            } catch (BusinessException e) {
	                addActionError("Agenda não existe.");
	                valido = false;
	            }
	        }

	        if (compromissoVo.getDescricao() == null || compromissoVo.getDescricao().trim().isEmpty()) {
	            addActionError("A descrição do compromisso é obrigatória.");
	            valido = false;
	        }

	        if (compromissoVo.getData() == null) {
	            addActionError("A data do compromisso é obrigatória.");
	            valido = false;
	        }
	        if (compromissoVo.getHora() == null) {
	            addActionError("A hora do compromisso é obrigatória.");
	            valido = false;
	        }

	        return valido;
		 
	 }
	
	
	//GETTERS E SETTERS --------------------------------------------------------------------------------------------------
	public CompromissoVo getCompromissoVo() {
		return compromissoVo;
	}
	public void setCompromissoVo(CompromissoVo compromissoVo) {
		this.compromissoVo = compromissoVo;
	}
	
	
	public List<CompromissoVo> getCompromissos() {
		return compromissos;
	}
	public void setCompromissos(List<CompromissoVo> compromissos) {
		this.compromissos = compromissos;
	}
	
	
	public List<AgendaVo> getAgendas() {
		return agendas;
	}
	public List<FuncionarioVo> getFuncionarios() {
		return funcionarios;
	}
	
	
	
	
	
}
