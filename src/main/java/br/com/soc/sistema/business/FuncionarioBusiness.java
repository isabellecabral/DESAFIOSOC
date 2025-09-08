package br.com.soc.sistema.business;

import java.util.ArrayList;
import java.util.List;

import br.com.soc.sistema.dao.FuncionarioDao;
import br.com.soc.sistema.exception.BusinessException;
import br.com.soc.sistema.filter.FuncionarioFilter;
import br.com.soc.sistema.vo.FuncionarioVo;

public class FuncionarioBusiness {

	private static final String FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO = "Foi informado um caracter no lugar de um numero";
	private FuncionarioDao dao;
	
	public FuncionarioBusiness() {
		this.dao = new FuncionarioDao();
	}
	
	public List<FuncionarioVo> trazerTodosOsFuncionarios(){
		return dao.findAllFuncionarios();
	}	
	
	public void salvarFuncionario(FuncionarioVo funcionarioVo) {
		
		validarCamposObrigatorios(funcionarioVo);
		try {
			
			dao.insertFuncionario(funcionarioVo);
		} catch (Exception e) {
			throw new BusinessException("Nao foi possivel realizar a inclusao do registro");
		}
		
	}	
	
	public void atualizarFuncionario (FuncionarioVo funcionarioVo) {
		
		validarCamposObrigatorios(funcionarioVo);
		try {
			dao.updateFuncionario(funcionarioVo);
		}catch(Exception e) {
			throw new BusinessException("Nao foi possivel realizar a Atualização do registro");
		}
	}
	
	public String excluirFuncionario (FuncionarioVo funcionarioVo) {
	  	
	    
	    try {	
			dao.deleteFuncionario(funcionarioVo);
			return "Funcionário e seus compromissos excluídos com sucesso";
		}catch(Exception e) {
			throw new BusinessException("Não foi possível excluir o funcionário");
		}
	}
	
	public List<FuncionarioVo> filtrarFuncionarios(FuncionarioFilter filter){
		List<FuncionarioVo> funcionarios = new ArrayList<>();
		
		switch (filter.getOpcoesCombo()) {
			case ID:
				
				 String valor = filter.getValorBusca();
				    if (valor == null || valor.trim().isEmpty()) {
				    	 funcionarios.addAll(dao.findAllFuncionarios());
				         break;				    
				         }
				try {
					Integer codigo = Integer.parseInt(filter.getValorBusca());
					FuncionarioVo f = dao.findByCodigo(codigo);
					if(f!=null) {
						funcionarios.add(f);
					}
				}catch (NumberFormatException e) {
					throw new BusinessException(FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO);
				}
			break;

			case NOME:
				funcionarios.addAll(dao.findAllByNome(filter.getValorBusca()));
			break;
		}
		
		return funcionarios;
	}
	
	public FuncionarioVo buscarFuncionarioPor(String codigo) {
		try {
			Integer cod = Integer.parseInt(codigo);
			return dao.findByCodigo(cod);
		}catch (NumberFormatException e) {
			throw new BusinessException(FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO);
		}
	}
	
	
	
	//VALIDAÇÕES --------------------------------------------------------------------------------------------------------
	
	
	public void validarCamposObrigatorios(FuncionarioVo funcionarioVo) {
		if(funcionarioVo.getNome().isEmpty() || funcionarioVo.getNome().trim().isEmpty()) {
			throw new BusinessException("Nome do Funcionario não pode ser em branco");
		}
		if(funcionarioVo.getNome().matches(".*\\d.*")) { 
	        throw new BusinessException("Nome do Funcionário não pode conter números");
	    }
	}
}
