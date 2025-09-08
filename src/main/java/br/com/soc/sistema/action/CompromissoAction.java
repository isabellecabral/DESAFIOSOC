package br.com.soc.sistema.action;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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


public class CompromissoAction extends Action{

	CompromissoVo compromissoVo = new CompromissoVo();
	private List <CompromissoVo> compromissos = new ArrayList<>();
	private List <AgendaVo> agendas = new ArrayList<>();
	private List <FuncionarioVo> funcionarios = new ArrayList<>();
	
	private CompromissoBusiness business = new CompromissoBusiness();
	private AgendaBusiness agendaBusiness = new AgendaBusiness();
	private FuncionarioBusiness funcionarioBusiness = new FuncionarioBusiness();
	
	private DateTimeFormatter dataFormatterBanco = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	private DateTimeFormatter dataFormatterView = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	
	
	
	
	public String todos() {	
		carregarListas();
		return SUCCESS;
	}

	
	public String novo() {
		compromissoVo = new CompromissoVo(); 
		carregarListasParaForm();
		return INPUT;
	}
	
	public String salvar() {
        try {
            business.salvarCompromisso(compromissoVo);
        }catch(BusinessException e) {
        	addActionError("Erro ao salvar compromisso: " + e.getMessage());
    		carregarListasParaForm();	        
        	compromissoVo.setRowid(null);
            return INPUT;
        }    	
		carregarListas();	        
        return REDIRECT;
	}
	
	
	 public String editar() {		 
        if (compromissoVo.getRowid() != null) {
        	compromissoVo = business.buscarCompromissoPor(compromissoVo.getRowid());
        	

            if (compromissoVo.getData() != null && !compromissoVo.getData().isEmpty()) {
                LocalDate data = LocalDate.parse(compromissoVo.getData(), dataFormatterBanco);
                compromissoVo.setData(data.format(dataFormatterView));
            }
        	
        }
        
        else {
        	compromissoVo = new CompromissoVo();
        }
        carregarListasParaForm();
        return INPUT;
    }
	 
	 
	 public String atualizar() {	 	 
        try {
            business.atualizarCompromisso(compromissoVo);
        }catch (BusinessException e) {
            addActionError("Erro ao atualizar compromisso: " + e.getMessage());
            carregarListasParaForm();	        
            return INPUT;
        }
		carregarListas();
        return REDIRECT;
	 }

	 
	 
	 public String excluir() {
		try {
            business.excluirCompromisso(compromissoVo);
        }catch (BusinessException e) {
            addActionError("Erro ao excluir compromisso: " + e.getMessage());
            carregarListas();
            return INPUT;
        }
		carregarListas();
		return REDIRECT;  
	 }
	 
	//CARREGAR LISTAS-------------------------------------------------------------------------------------------------------------
	 
	 private void carregarListasParaForm() {
		 agendas = agendaBusiness.trazerTodasAgendas();
		 funcionarios = funcionarioBusiness.trazerTodosOsFuncionarios();
	 }
	 
	 private void carregarListas() {
		 
		 compromissos = business.trazerTodosOsCompromissos();
		 
		  for (CompromissoVo c : compromissos) {
			  try {
				  
				  if (c.getData() != null && !c.getData().isEmpty()) {
					  LocalDate data = LocalDate.parse(c.getData(), dataFormatterBanco);
					  c.setData(data.format(dataFormatterView));
				  }
			  }catch(Exception e) {
				  
			  }
		    }
		 carregarListasParaForm();
		 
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
