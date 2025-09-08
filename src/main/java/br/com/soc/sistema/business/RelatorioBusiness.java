package br.com.soc.sistema.business;

import java.sql.SQLException;
import java.util.List;

import br.com.soc.sistema.dao.RelatorioDao;
import br.com.soc.sistema.vo.RelatorioVo;

public class RelatorioBusiness {

    private RelatorioDao dao = new RelatorioDao();
    
    public List<RelatorioVo> gerarRelatorio(RelatorioVo filtro) throws SQLException {
        // Valida datas

    	
        if (filtro.getDataInicial() == null || filtro.getDataFinal() == null) {
            throw new IllegalArgumentException("As datas não podem ser nulas");
        }
        if (filtro.getDataInicial().after(filtro.getDataFinal())) {
            throw new IllegalArgumentException("Data inicial não pode ser maior que a final");
        }

        return dao.listarPorPeriodo(filtro);
    }
}
