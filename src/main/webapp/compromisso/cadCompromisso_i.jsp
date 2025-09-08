<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><s:text name="label.titulo.pagina.cadastro"/></title>
    <link rel='stylesheet' href='webjars/bootstrap/5.1.3/css/bootstrap.min.css'>
</head>
<body class="bg-secondary">
<div class="container">
	<s:form id="formCompromisso" action="%{compromissoVo.rowid != null ? 'atualizarCompromissos' : 'salvarCompromissos'}">
	    <s:hidden name="compromissoVo.rowid"/>
        <div class="card mt-5">
            <div class="card-header">
                <div class="row">
                    <div class="col-sm-5">
                        <s:url action="todosCompromissos" var="todos"/>
                        <a href="${todos}" class="btn btn-success"><s:text name="label.compromissos"/></a>
                    </div>
                    <div class="col-sm">
                        <s:if test="%{compromissoVo.rowid == null || compromissoVo.rowid.trim() == ''}">
                            <h5 class="card-title"><s:text name="label.novo.compromisso"/></h5>
                        </s:if>
                        <s:else>
                            <h5 class="card-title"><s:text name="label.editar.compromisso"/></h5>
                        </s:else>
                    </div>
                </div>
            </div>

            <div class="card-body">
                <s:actionerror cssClass="alert alert-danger"/>

                <div class="row align-items-center mt-3">
                    <label for="agenda" class="col-sm-2 col-form-label text-center">
                        <s:text name="label.agenda"/>
                    </label>
                    <div class="col-sm-4">
                        <s:select cssClass="form-select" name="compromissoVo.agendaId"
                                  list="agendas" listKey="rowid" listValue="nome"
                                  headerKey="" headerValue="-- Selecione a Agenda --"/>
                    </div>
                </div>

                <div class="row align-items-center mt-3">
                    <label for="funcionario" class="col-sm-2 col-form-label text-center">
                        <s:text name="label.funcionario"/>
                    </label>
                    <div class="col-sm-4">
                        <s:select cssClass="form-select" name="compromissoVo.funcionarioId"
                                  list="funcionarios" listKey="rowid" listValue="nome"
                                  headerKey="" headerValue="-- Selecione o Funcionário --"/>
                    </div>
                </div>

                <div class="row align-items-center mt-3">
                    <label for="descricao" class="col-sm-2 col-form-label text-center">
                        <s:text name="label.descricao"/>
                    </label>
                    <div class="col-sm-6">
                        <s:textfield cssClass="form-control" name="compromissoVo.descricao"/>
                    </div>
                </div>

				
                <div class="row align-items-center mt-3">
                    <label for="data" class="col-sm-2 col-form-label text-center">
                        <s:text name="label.data"/>
                    </label>
                    <div class="col-sm-4">
                        <s:textfield cssClass="form-control" 
						name="compromissoVo.data"
						placeholder="DD-MM-AAAA"/>
                    </div>
                </div>

                <div class="row align-items-center mt-3">
                    <label for="hora" class="col-sm-2 col-form-label text-center">
                        <s:text name="label.hora"/>
                    </label>
                    <div class="col-sm-4">
                        <s:textfield cssClass="form-control" 
						name="compromissoVo.hora"
						placeholder="09:30"/>
                    </div>
                </div>
				
				
            </div>

            <div class="card-footer">
                <button class="btn btn-primary col-sm-4 offset-sm-1"><s:text name="label.salvar"/></button>
                <button type="button" class="btn btn-secondary col-sm-4 offset-sm-2" onclick="limparFormulario()"><s:text name="label.limparFormulario"/></button>
            </div>
        </div>
    </s:form>
</div>

<script src="https://cdnjs.cloudflare.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="https://cdnjs.cloudflare.com/ajax/libs/jquery.mask/1.14.16/jquery.mask.min.js"></script>

<script>
$(document).ready(function(){
    // Máscara para data YYYY-MM-DD
    $('input[name="compromissoVo.data"]').mask('00-00-0000');

    // Máscara para hora HH:mm
    $('input[name="compromissoVo.hora"]').mask('00:00');
});
</script>

<script src="webjars/bootstrap/5.1.3/js/bootstrap.bundle.min.js"></script>
<script src="js/limparFormulario.js"></script>
</body>
</html>
