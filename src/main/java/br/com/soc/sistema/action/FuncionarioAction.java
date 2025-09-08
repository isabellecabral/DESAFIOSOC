package br.com.soc.sistema.action;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.opensymphony.xwork2.ActionContext;

import br.com.soc.sistema.business.FuncionarioBusiness;
import br.com.soc.sistema.exception.BusinessException;
import br.com.soc.sistema.filter.FuncionarioFilter;
import br.com.soc.sistema.infra.Action;
import br.com.soc.sistema.infra.OpcoesComboBuscar;
import br.com.soc.sistema.vo.FuncionarioVo;

public class FuncionarioAction extends Action {
	
	private List<FuncionarioVo> funcionarios = new ArrayList<>();
	private FuncionarioBusiness business = new FuncionarioBusiness();
	private FuncionarioFilter filtrar = new FuncionarioFilter();
	private FuncionarioVo funcionarioVo = new FuncionarioVo();
	
	public String todos() {
		funcionarios.addAll(business.trazerTodosOsFuncionarios());	

		return SUCCESS;
	}
	
	
	//IMPLEMENTAR LISTA DE FUNCIONARIOS SE NÃO DER CERTO
	
	public String filtrar() {
		if(filtrar.isNullOpcoesCombo())
			return REDIRECT;
		
		funcionarios = business.filtrarFuncionarios(filtrar);
		
		return SUCCESS;
	}
	
	public String novo() {
		 funcionarioVo = new FuncionarioVo();
		 return INPUT;
	}
	
	public String salvar() {
		  try {
	            business.salvarFuncionario(funcionarioVo);
	        }catch(BusinessException e) {
	        	addActionError("Erro ao salvar funcionário: " + e.getMessage());
	        	funcionarioVo.setRowid(null);
	            return INPUT;
	        }    	
	        return REDIRECT;
	}
	
	public String editar() {
		if(funcionarioVo.getRowid() != null) {
			
			funcionarioVo = business.buscarFuncionarioPor(funcionarioVo.getRowid());
		}else {
			 funcionarioVo = new FuncionarioVo();

		}
		
		return INPUT;
	}

	
	public String atualizar() {
	    System.out.println("FuncVo.rowid: " + funcionarioVo.getRowid());
	    System.out.println("FuncVo.nome: " + funcionarioVo.getNome());

	    try {
	    	business.atualizarFuncionario(funcionarioVo);
	    }catch(BusinessException e) {
	    	 addActionError("Erro ao atualizar Funcionário: " + e.getMessage());
            return INPUT;
	    }
	    return REDIRECT;
	}
	
	public String excluir() {
		
		try {
		      business.excluirFuncionario(funcionarioVo);
		}catch (BusinessException e) {
            addActionError("Erro ao excluir Funcionário: " + e.getMessage());
            funcionarios = business.trazerTodosOsFuncionarios();
            return INPUT;
        }
		ActionContext.getContext().getSession().put("successMessage", "Funcionário e seus compromissos excluídos");
		return REDIRECT;  
	}
	
	
	
	public List<OpcoesComboBuscar> getListaOpcoesCombo(){
		return Arrays.asList(OpcoesComboBuscar.values());
	}
	
	public List<FuncionarioVo> getFuncionarios() {
		return funcionarios;
	}

	public void setFuncionarios(List<FuncionarioVo> funcionarios) {
		this.funcionarios = funcionarios;
	}

	public FuncionarioFilter getFiltrar() {
		return filtrar;
	}

	public void setFiltrar(FuncionarioFilter filtrar) {
		this.filtrar = filtrar;
	}

	public FuncionarioVo getFuncionarioVo() {
		return funcionarioVo;
	}

	public void setFuncionarioVo(FuncionarioVo funcionarioVo) {
		this.funcionarioVo = funcionarioVo;
	}
}
