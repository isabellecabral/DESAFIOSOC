package br.com.soc.sistema.action;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
	
	public String filtrar() {
		if(filtrar.isNullOpcoesCombo())
			return REDIRECT;
		
		funcionarios = business.filtrarFuncionarios(filtrar);
		
		return SUCCESS;
	}
	
	public String novo() {
		 
		if(funcionarioVo.getNome() == null || funcionarioVo.getNome().trim().isEmpty()) 
		 {
		        addActionError("O nome do funcionário é obrigatório.");
	        	funcionarioVo.setRowid(null);
		        return INPUT;
	    }		
		try {
            business.salvarFuncionario(funcionarioVo);
        }catch(BusinessException e) {
        	funcionarioVo.setRowid(null);
        	 addActionError("Erro ao salvar compromisso: " + e.getMessage());
             return INPUT;
        }    
		return REDIRECT;

	}
	
	public String editar() {
		if(funcionarioVo.getRowid() == null)
			return REDIRECT;
		
		funcionarioVo = business.buscarFuncionarioPor(funcionarioVo.getRowid());
		
		return INPUT;
	}

	
	public String atualizar() {
	    System.out.println("FuncVo.rowid: " + funcionarioVo.getRowid());
	    System.out.println("FuncVo.nome: " + funcionarioVo.getNome());

	    if(funcionarioVo.getNome() == null || funcionarioVo.getNome().trim().isEmpty()) {
	        addActionError("O nome do funcionário é obrigatório.");
	        return INPUT; // Retorna para o mesmo JSP com a mensagem
	    }

	    business.atualizarFuncionario(funcionarioVo);
	    return REDIRECT;
	}
	
	public String excluir() {
		
		System.out.println("FuncVo.rowid: " + funcionarioVo.getRowid());

		if(funcionarioVo.getRowid()==null)
			return REDIRECT;
		business.excluirFuncionario(funcionarioVo);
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
