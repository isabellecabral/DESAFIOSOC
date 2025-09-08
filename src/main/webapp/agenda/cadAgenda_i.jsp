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
    <s:form id ="formAgenda" action="%{agendaVo.rowid != null ? 'atualizarAgendas' : 'salvarAgendas'}">
        <div class="card mt-5">
            <div class="card-header">
                <div class="row">
                    <div class="col-sm-5">
                        <s:url action="todosAgendas" var="todos"/>
                        <a href="${todos}" class="btn btn-success"><s:text name="label.todasAgendas"/></a>
                    </div>
                    <div class="col-sm">
                        <s:if test="%{agendaVo.rowid == null || agendaVo.rowid.trim() == ''}">
                            <h5 class="card-title"><s:text name="label.novaAgenda"/></h5>
                        </s:if>
                        <s:else>
                            <h5 class="card-title"><s:text name="label.editarAgenda"/></h5>
                        </s:else>
                    </div>
                </div>
            </div>

            <div class="card-body">
                <s:actionerror cssClass="alert alert-danger" />

                <div class="row align-items-center">
                    <label for="id" class="col-sm-1 col-form-label text-center"><s:text name="label.id"/></label>
                    <div class="col-sm-2">
                        <s:textfield cssClass="form-control" id="id" name="agendaVo.rowid" readonly="true"/>
                    </div>
                </div>

                <div class="row align-items-center mt-3">
                    <label for="nome" class="col-sm-1 col-form-label text-center"><s:text name="label.nome"/></label>
                    <div class="col-sm-5">
                        <s:textfield cssClass="form-control" id="nome" name="agendaVo.nome"/>
                    </div>
                </div>

                <div class="row align-items-center mt-3">
                    <label for="periodo" class="col-sm-2 col-form-label text-center"><s:text name="label.periodoDisponivel"/></label>
                    <div class="col-sm-3">
                        <s:select cssClass="form-select"
                                  name="agendaVo.periodoDisponivel"
                                  list="#{'Manhã':'Manhã','Tarde':'Tarde','Ambos':'Ambos'}"/>
                    </div>
                </div>
            </div>

            <div class="card-footer">
                <div class="form-row">
                    <button class="btn btn-primary col-sm-4 offset-sm-1"><s:text name="label.salvar"/></button>
                    <button type="button" class="btn btn-secondary col-sm-4 offset-sm-2" onclick="limparFormularioAgenda()"><s:text name="label.limparFormulario"/></button>
                </div>
            </div>
        </div>
    </s:form>
</div>

<script src="js/limparFormularioAgenda.js"></script>
<script src="webjars/bootstrap/5.1.3/js/bootstrap.bundle.min.js"></script>
</body>
</html>
