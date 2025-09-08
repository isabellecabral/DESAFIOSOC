package br.com.soc.sistema.action;

import java.util.ArrayList;
import java.util.List;

import br.com.soc.sistema.business.RelatorioBusiness;
import br.com.soc.sistema.infra.Action;
import br.com.soc.sistema.vo.RelatorioVo;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.struts2.ServletActionContext;

import javax.servlet.http.HttpServletResponse;
import java.io.OutputStream;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class RelatorioAction extends Action{


    private RelatorioVo relatorioVo = new RelatorioVo();
    private List<RelatorioVo> relatorios = new ArrayList<>();
    private RelatorioBusiness business = new RelatorioBusiness();
	
    

	private DateTimeFormatter dataFormatterView = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    
    public String todos() {
    	
    	 try {
             relatorios = business.gerarRelatorio(relatorioVo);
             formatarDatas();
         } catch (SQLException e) {
             e.printStackTrace();
             addActionError("Erro ao carregar relatório: " + e.getMessage());
         } catch (IllegalArgumentException e) {
             addActionError(e.getMessage());
         }
         return SUCCESS;
    }
    
    public String gerar() {
    	
        try {
            relatorios = business.gerarRelatorio(relatorioVo);
            formatarDatas();

            if (relatorios == null || relatorios.isEmpty()) {
                addActionMessage("Nenhum compromisso encontrado para o período informado.");
            }

        } catch (SQLException e) {
            addActionError("Erro ao gerar relatório: " + e.getMessage());
            return INPUT;
        } catch (IllegalArgumentException e) {
            addActionError(e.getMessage());
            return INPUT;
        } catch (Exception e) {
            addActionError(e.getMessage());
            return REDIRECT;
        }
        return SUCCESS;
    }
    
    public String exportarExcel() {
        try {
        	
        	
        	
        	//List<RelatorioVo> lista = business.gerarRelatorio(relatorioVo);
        	 this.relatorios = business.gerarRelatorio(relatorioVo);
             List<RelatorioVo> lista = this.relatorios;
             
             formatarDatas();
        	
        	// Cria o workbook e a planilha
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Compromissos");

            // Cria o cabeçalho
            Row header = sheet.createRow(0);
            String[] colunas = {"ID Funcionário", "Nome Funcionário", "ID Agenda", "Nome Agenda", "Data", "Hora"};
            for (int i = 0; i < colunas.length; i++) {
                Cell cell = header.createCell(i);
                cell.setCellValue(colunas[i]);
            }

            // Preenche as linhas com os dados
            //List<RelatorioVo> lista = this.relatorios; // usa a lista já filtrada
            int rowNum = 1;
            for (RelatorioVo r : lista) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(r.getFuncionarioId());
                row.createCell(1).setCellValue(r.getFuncionarioNome());
                row.createCell(2).setCellValue(r.getAgendaId());
                row.createCell(3).setCellValue(r.getAgendaNome());
                row.createCell(4).setCellValue(r.getDataString()); // formate se quiser dd/MM/yyyy
                row.createCell(5).setCellValue(r.getHora());
            }

            // Ajusta o tamanho das colunas
            for (int i = 0; i < colunas.length; i++) {
                sheet.autoSizeColumn(i);
            }

            // Configura a resposta HTTP
            HttpServletResponse response = ServletActionContext.getResponse();
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment; filename=compromissos.xlsx");

            // Escreve o arquivo no OutputStream
            OutputStream out = response.getOutputStream();
            workbook.write(out);
            out.flush();
            workbook.close();

        } catch (Exception e) {
            e.printStackTrace();
            addActionError("Erro ao gerar Excel: " + e.getMessage());
        }

        return NONE; // evita que o Struts tente renderizar JSP
    }
    
    private void formatarDatas() {
    	 for (RelatorioVo r : relatorios) {
    	        if (r.getData() != null) {
    	            String dataFormatada;

    	            if (r.getData() instanceof java.sql.Date) {
    	                // Para java.sql.Date
    	                java.sql.Date sqlDate = (java.sql.Date) r.getData();
    	                dataFormatada = sqlDate.toLocalDate().format(dataFormatterView);
    	            } else if (r.getData() instanceof java.util.Date) {
    	                // Para java.util.Date
    	                java.util.Date utilDate = (java.util.Date) r.getData();
    	                LocalDate dataLocal = utilDate.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
    	                dataFormatada = dataLocal.format(dataFormatterView);
    	                } else {
    	                    dataFormatada = "";
    	                }	
    	            r.setDataString(dataFormatada);
    	        }
    	    }
    }
    
    
 // GETTERS e SETTERS
    public RelatorioVo getRelatorioVo() { return relatorioVo; }
    public void setRelatorioVo(RelatorioVo relatorioVo) { this.relatorioVo = relatorioVo; }

    public List<RelatorioVo> getRelatorios() { return relatorios; }
    public void setRelatorios(List<RelatorioVo> relatorios) { this.relatorios = relatorios; }
}
