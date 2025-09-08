package br.com.soc.sistema.business;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import br.com.soc.sistema.dao.AgendaDao;
import br.com.soc.sistema.dao.CompromissoDao;
import br.com.soc.sistema.dao.FuncionarioDao;
import br.com.soc.sistema.exception.BusinessException;
import br.com.soc.sistema.vo.AgendaVo;
import br.com.soc.sistema.vo.CompromissoVo;

public class CompromissoBusiness {
	private static final String FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO = "Foi informado um caracter no lugar de um numero";
	private CompromissoDao dao;
	private AgendaDao agendaDao;
	private FuncionarioDao funcionarioDao;
	
	private DateTimeFormatter dataFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private DateTimeFormatter horaFormatter = DateTimeFormatter.ofPattern("HH:mm");
    
    private DateTimeFormatter dataFormatterEntrada = DateTimeFormatter.ofPattern("dd-MM-yyyy");

	
	public CompromissoBusiness(){
		this.dao = new CompromissoDao();
		this.agendaDao = new AgendaDao();
		this.funcionarioDao = new FuncionarioDao();
	}
	
	public List<CompromissoVo> trazerTodosOsCompromissos(){
		return dao.findAllCompromissos();
	}
	
	public void salvarCompromisso(CompromissoVo compromissoVo) {
		
		
			validarCamposObrigatorios(compromissoVo);	
			validarFuncionario(compromissoVo.getFuncionarioId());
			validarAgenda(compromissoVo.getAgendaId());
			validarDisponibilidade(compromissoVo);
		try {	
			
			LocalDate data = LocalDate.parse(compromissoVo.getData(), dataFormatterEntrada);
			compromissoVo.setData(data.format(dataFormatter)); 
		
			dao.insertCompromisso(compromissoVo);
		} catch (Exception e) {
			throw new BusinessException("Nao foi possivel realizar a inclusao do compromisso");
		}
	}
	
	
	
	public void atualizarCompromisso(CompromissoVo compromissoVo) {

	
		validarCamposObrigatorios(compromissoVo);
		validarFuncionario(compromissoVo.getFuncionarioId());
		validarAgenda(compromissoVo.getAgendaId());
		validarDisponibilidade(compromissoVo);
		try {
			LocalDate data = LocalDate.parse(compromissoVo.getData(), dataFormatterEntrada);
			compromissoVo.setData(data.format(dataFormatter)); 
			
			dao.updateCompromisso(compromissoVo);
		}catch(Exception e) {
			throw new BusinessException("Nao foi possivel atualizar o compromisso");
		}
	}
	
	public void excluirCompromisso(CompromissoVo compromissoVo) {
		try {
            dao.deleteCompromisso(compromissoVo);
        } catch (Exception e) {
            throw new BusinessException("Não foi possível excluir o compromisso");
        }
	}
	
	
	public CompromissoVo buscarCompromissoPor(String codigo) {
		try {
			Integer cod = Integer.parseInt(codigo);
			return dao.findByCodigo(cod);
		}catch(NumberFormatException e) {
			throw new BusinessException (FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO);
		}
	}

	
	
//MÉTODOS DE VALIDAÇÃO ---------------------------------------------------------------------------------------
	
	private void validarCamposObrigatorios(CompromissoVo compromissoVo) {
		
		if(compromissoVo.getAgendaId() == null || compromissoVo.getAgendaId().trim().isEmpty()) {
			throw new BusinessException ("A agenda é obrigatória");
		}
		if(compromissoVo.getFuncionarioId() == null || compromissoVo.getFuncionarioId().trim().isEmpty()) {
			throw new BusinessException ("O funcionário responsável é obrigatório");
		}
		if(compromissoVo.getDescricao() == null || compromissoVo.getDescricao().trim().isEmpty()) {
			throw new BusinessException ("A descrição do compromisso é obrigatória");
		}
		if (compromissoVo.getData() == null || compromissoVo.getData().trim().isEmpty() ){
            throw new BusinessException("A data do compromisso é obrigatória.");
        }
        if (compromissoVo.getHora() == null || compromissoVo.getHora().trim().isEmpty()) {
            throw new BusinessException("O horário do compromisso é obrigatório.");
        }
				
	}
	
	public void validarFuncionario(String funcionarioId) {
		try {
		    if(funcionarioDao.findByCodigo(Integer.parseInt(funcionarioId)) == null)
		        throw new BusinessException("Funcionário não existe.");
		} catch (NumberFormatException e) {
		    throw new BusinessException(FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO);
		}
		
	}
	
	public void validarAgenda(String agendaId) {
		try {
			
			if(agendaDao.findByCodigo(Integer.parseInt(agendaId)) == null) {
				throw new BusinessException("Agenda não existe.");
			}
		}catch(NumberFormatException e) {
		    throw new BusinessException(FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO);
		}
	}
	
	public void validarDisponibilidade(CompromissoVo compromissoVo) {
		
		LocalTime hora;
		LocalDate data;

		try {
			hora = LocalTime.parse(compromissoVo.getHora(), horaFormatter);
            //data = LocalDate.parse(compromissoVo.getData(), dataFormatter);
			data = LocalDate.parse(compromissoVo.getData(), dataFormatterEntrada);
        } catch (Exception e) {
            throw new BusinessException("Data ou hora inválida.");
        }
	    
		if (data.isBefore(LocalDate.now())) {
		    throw new BusinessException("Não é permitido marcar compromissos em datas passadas.");
		}

	    AgendaVo agenda = agendaDao.findByCodigo(Integer.parseInt(compromissoVo.getAgendaId()));
	    if (agenda != null) {
	        String periodo = agenda.getPeriodoDisponivel();

		    if ("Manhã".equalsIgnoreCase(periodo) && (hora.isBefore(LocalTime.of(6, 0)) || hora.isAfter(LocalTime.of(12,0)))) {
		        throw new BusinessException("Compromissos dessa agenda só podem ser marcados de manhã (06h às 12h).");
		    }
		    if ("Tarde".equalsIgnoreCase(periodo) && (hora.isBefore(LocalTime.of(12, 0))|| hora.isAfter(LocalTime.of(18,0)))) {
		        throw new BusinessException("Compromissos dessa agenda só podem ser marcados à tarde (12h às 18h).");
		    }
		    if ("Ambos".equalsIgnoreCase(periodo) && (hora.isBefore(LocalTime.of(6,0)) || hora.isAfter(LocalTime.of(18,0)))) {
		    
		        throw new BusinessException("Compromissos dessa agenda só podem ser marcados entre 06h e 18h.");
		     }
		    
	    }
	}
}
