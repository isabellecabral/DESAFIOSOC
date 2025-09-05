package br.com.soc.sistema.vo;

public class AgendaVo {
	private String nome;
	private String periodoDisponivel;
	private String rowid;
			
	public AgendaVo() {
		
	}

	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getPeriodoDisponivel() {
		return periodoDisponivel;
	}
	public void setPeriodoDisponivel(String periodoDisponivel) {
		this.periodoDisponivel = periodoDisponivel;
	}
	public String getRowid() {
		return rowid;
	}
	public void setRowid(String rowid) {
		this.rowid = rowid;
	}
	
	
}
