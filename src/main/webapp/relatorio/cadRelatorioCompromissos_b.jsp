<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><s:text name="label.titulo.pagina.relatorio"/></title>
    <link rel='stylesheet' href='webjars/bootstrap/5.1.3/css/bootstrap.min.css'>
</head>
<body class="bg-secondary">
<div class="container mt-5">
	
<style>
@media print {
    .btn { display: none; }
}
</style>

    <!-- Filtros do relatório -->
    <div class="row mb-3">
        <div class="col-sm-12">
            <s:form action="gerarRelatorios">
				
			
                <div class="row g-2 align-items-end">
                    <div class="col-auto">
                        <label><s:text name="label.filtro.dataInicial"/></label>
                        <!-- input puro para garantir type="date" -->
                        <input type="date" name="relatorioVo.dataInicial" value="%{relatorioVo.dataInicial}" class="form-control"/>
                    </div>
                    <div class="col-auto">
                        <label><s:text name="label.filtro.dataFinal"/></label>
                        <input type="date" name="relatorioVo.dataFinal"  value="%{relatorioVo.dataFinal}" class="form-control"/>
                    </div>
                    <div class="col-auto">
                        <s:submit value="%{getText('label.gerar.relatorio')}" cssClass="btn btn-primary"/>
                    </div>
                </div>
            </s:form>
        </div>
    </div>

    <!-- Mensagens -->
    <s:actionmessage cssClass="alert alert-info"/>
    <s:actionerror cssClass="alert alert-danger"/>

    <!-- Tabela de resultados -->
    <div class="row">
        <table class="table table-light table-striped align-middle">
            <thead>
                <tr>
                    <th><s:text name="label.id.funcionario"/></th>
                    <th><s:text name="label.nome.funcionario"/></th>
                    <th><s:text name="label.id.agenda"/></th>
                    <th><s:text name="label.nome.agenda"/></th>
                    <th><s:text name="label.data"/></th>
                    <th><s:text name="label.hora"/></th>
                </tr>
            </thead>
            <tbody>
                <s:iterator value="relatorios">
                    <tr>

						<td>${funcionarioId}</td>
	                    <td>${funcionarioNome}</td>
	                    <td>${agendaId}</td>
	                    <td>${agendaNome}</td>
						<td>${dataString}</td>
						<td>${hora}</td>
                    </tr>
                </s:iterator>
            </tbody>
        

	<s:if test="relatorios != null && !relatorios.isEmpty()">
	    <tfoot class="table-secondary">
	        <tr>
	            <td colspan="6">
	                <!-- Botão Exportar Excel -->
	                <s:form action="exportarExcelRelatorios" theme="simple" method="post" style="display:inline-block;">
	                    <s:hidden name="relatorioVo.dataInicial" value="%{relatorioVo.dataInicial}" />
	                    <s:hidden name="relatorioVo.dataFinal" value="%{relatorioVo.dataFinal}" />
	                    <s:submit value="%{getText('label.exportar.excel')}" cssClass="btn btn-success"/>
	                </s:form>

	                <!-- Botão Imprimir -->
	                <button class="btn btn-warning" onclick="window.print()" style="margin-left:10px;">
	                    <s:text name="label.imprimir.relatorio"/>
	                </button>
	            </td>
	        </tr>
	    </tfoot>
	</s:if>
	
	</table>
</div>
</div>

<script src="webjars/bootstrap/5.1.3/js/bootstrap.bundle.min.js"></script>
</body>
</html>
