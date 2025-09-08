 package br.com.soc.sistema.vo;

 import java.util.Date;
public class RelatorioVo {

	private String rowid;
	private String funcionarioId;
	private String funcionarioNome;
	private String agendaId;
	private String agendaNome;
	private Date data;
	private String hora;
	private String dataString;
	
	private Date dataInicial;
	private Date dataFinal;
	public String getRowid() {
		return rowid;
	}
	public void setRowid(String rowid) {
		this.rowid = rowid;
	}
	public String getFuncionarioId() {
		return funcionarioId;
	}
	public void setFuncionarioId(String funcionarioId) {
		this.funcionarioId = funcionarioId;
	}
	public String getFuncionarioNome() {
		return funcionarioNome;
	}
	public void setFuncionarioNome(String funcionarioNome) {
		this.funcionarioNome = funcionarioNome;
	}
	public String getAgendaId() {
		return agendaId;
	}
	public void setAgendaId(String agendaId) {
		this.agendaId = agendaId;
	}
	public String getAgendaNome() {
		return agendaNome;
	}
	public void setAgendaNome(String agendaNome) {
		this.agendaNome = agendaNome;
	}
	public Date getData() {
		return data;
	}
	public void setData(Date data) {
		this.data = data;
	}
	public String getHora() {
		return hora;
	}
	public void setHora(String hora) {
		this.hora = hora;
	}
	public Date getDataInicial() {
		return dataInicial;
	}
	public void setDataInicial(Date dataInicial) {
		this.dataInicial = dataInicial;
	}
	public Date getDataFinal() {
		return dataFinal;
	}
	public void setDataFinal(Date dataFinal) {
		this.dataFinal = dataFinal;
	}
	
	public String getDataString() { return dataString; }
	public void setDataString(String dataString) { this.dataString = dataString; }
	
	
}
