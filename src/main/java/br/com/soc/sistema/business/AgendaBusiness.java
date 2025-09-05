package br.com.soc.sistema.business;

import java.util.List;

import br.com.soc.sistema.dao.AgendaDao;
import br.com.soc.sistema.exception.BusinessException;
import br.com.soc.sistema.vo.AgendaVo;

public class AgendaBusiness {
	
	private AgendaDao dao;
	private static final String FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO = "Foi informado um caracter no lugar de um numero";

	
	public AgendaBusiness(){
		this.dao = new AgendaDao();
	}

	
	//Listar todas as Agendas cadastradas
	
	 public List<AgendaVo> trazerTodasAgendas() {
	        return dao.findAllAgendas();
    }
	 
	 
	//OLHAR DEPOIS, ACHO QUE NÃO PRECISA ----------------------------------------------------------------------------------
	//Buscar agendar através do nome, isso tem que mudar!!!!!!!!
	 
	 public List<AgendaVo> buscarAgendasPorNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new BusinessException("Nome da agenda não pode ser vazio.");
        }
        return dao.findAllByName(nome);
	 }
	 
	 
	 //Buscar agenda por meio do código
	 
	 public AgendaVo buscarAgendaPor(String codigo) {
		 try {
				Integer cod = Integer.parseInt(codigo);
				return dao.findByCodigo(cod);
			}catch (NumberFormatException e) {
				throw new BusinessException(FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO);
			}
	 }
	 
	 //CRUD ---------------------------------------------------------------------------------------------
	 
	 //CRIAR E SALVAR AGENDA
	   
    
    public void salvarAgenda(AgendaVo agendaVo) {
		try {
			if(agendaVo.getNome().isEmpty() || agendaVo.getNome().trim().isEmpty()) {
				throw new IllegalArgumentException("Nome da Agenda não pode ser em branco");
			}
			if (agendaVo.getPeriodoDisponivel() == null || agendaVo.getPeriodoDisponivel().trim().isEmpty()) {
	            throw new BusinessException("Período disponível é obrigatório.");
			}
			dao.insertAgenda(agendaVo);
			}catch (Exception e) {
			throw new BusinessException("Nao foi possivel realizar a inclusao do registro");
			
			}
    }
    
    //ATUALIZAR AGENDA
   
    
    public void atualizarAgenda(AgendaVo agendaVo) {
		try {
			 	System.out.println("Atualizando funcionário com rowid = " + agendaVo.getRowid());
			if(agendaVo.getNome().isEmpty())
		        throw new BusinessException("Nome da agenda não pode ser vazio");
			 if (agendaVo.getPeriodoDisponivel() == null || agendaVo.getPeriodoDisponivel().trim().isEmpty()) {
		            throw new BusinessException("Período disponível é obrigatório.");
		        }
			dao.updateAgenda(agendaVo);
		}catch(Exception e) {
			throw new BusinessException("Nao foi possivel realizar a Atualização do registro");
		}
	}
    
      
    public void excluirAgenda (AgendaVo agendaVo) {
		//IMPLEMENTAR VALIDAÇÃO DE COMPROMISSOS DEPOIS

		dao.deleteAgenda(agendaVo);
	}
    
    
  
	
}
