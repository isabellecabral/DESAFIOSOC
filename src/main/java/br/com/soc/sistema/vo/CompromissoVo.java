package br.com.soc.sistema.vo;

import java.time.LocalDateTime;

public class CompromissoVo {
	
	  private String rowid;
	    private String agendaId;        
	    private String funcionarioId;  
	    private String descricao;
	    private String data; // formato: yyyy-MM-dd
	    private String hora; // formato: HH:mm                

	    public CompromissoVo() {}
	    
	    public String getRowid() {
	        return rowid;
	    }

	    public void setRowid(String rowid) {
	        this.rowid = rowid;
	    }

	    public String getAgendaId() {
	        return agendaId;
	    }

	    public void setAgendaId(String agendaId) {
	        this.agendaId = agendaId;
	    }

	    public String getFuncionarioId() {
	        return funcionarioId;
	    }

	    public void setFuncionarioId(String funcionarioId) {
	        this.funcionarioId = funcionarioId;
	    }

	    public String getDescricao() {
	        return descricao;
	    }

	    public void setDescricao(String descricao) {
	        this.descricao = descricao;
	    }


		public String getData() {
			return data;
		}

		public void setData(String data) {
			this.data = data;
		}

		public String getHora() {
			return hora;
		}

		public void setHora(String hora) {
			this.hora = hora;
		}

		@Override
		public String toString() {
			return "CompromissoVo [rowid=" + rowid + ", agendaId=" + agendaId + ", funcionarioId=" + funcionarioId
					+ ", descricao=" + descricao + ", data=" + data + ", hora=" + hora + "]";
		}

	   
	

}
