<%@ page language="java" contentType="text/html; charset=ISO-8859-1"  pageEncoding="UTF8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF8">
    <title>Cadastro de Agenda</title>
    <link rel='stylesheet' href='webjars/bootstrap/5.1.3/css/bootstrap.min.css'>
</head>
<body class="bg-secondary">
<div class="container">
    <s:form action="%{agendaVo.rowid != null ? 'atualizarAgendas' : 'novoAgendas'}">
        <div class="card mt-5">
            <div class="card-header">
				<s:if test="%{agendaVo.rowid == null || agendaVo.rowid.trim() == ''}">
				       <h5>Nova Agenda</h5>
				   </s:if>
				   <s:else>
				       <h5>Editar Agenda</h5>
				   </s:else>
            </div>
            <div class="card-body">
				<!--Para tratar erros-->
				<s:actionerror cssClass="alert alert-danger" />
                <div class="row align-items-center">
                    <label for="id" class="col-sm-1 col-form-label text-center">Código:</label>
                    <div class="col-sm-2">
                        <s:textfield cssClass="form-control" id="id" name="agendaVo.rowid" readonly="true"/>
                    </div>
                </div>
                <div class="row align-items-center mt-3">
                    <label for="nome" class="col-sm-1 col-form-label text-center">Nome:</label>
                    <div class="col-sm-5">
                        <s:textfield cssClass="form-control" id="nome" name="agendaVo.nome"/>
                    </div>
                </div>
                <div class="row align-items-center mt-3">
                    <label for="periodo" class="col-sm-2 col-form-label text-center">Período Disponível:</label>
                    <div class="col-sm-3">
                        <s:select cssClass="form-select"
                                  name="agendaVo.periodoDisponivel"
                                  list="#{'Manhã':'Manhã','Tarde':'Tarde','Ambos':'Ambos'}"/>
                    </div>
                </div>
            </div>
            <div class="card-footer">
                <button class="btn btn-primary col-sm-4 offset-sm-1">Salvar</button>
                <button type="reset" class="btn btn-secondary col-sm-4 offset-sm-2">Limpar Formulário</button>
            </div>
        </div>
    </s:form>
</div>
<script src="webjars/bootstrap/5.1.3/js/bootstrap.bundle.min.js"></script>
</body>
</html>
