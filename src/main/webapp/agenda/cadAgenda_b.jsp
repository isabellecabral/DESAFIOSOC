<%@ page language="java" contentType="text/html; charset=ISO-8859-1"  pageEncoding="UTF8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF8">
    <title>Agendas</title>
    <link rel='stylesheet' href='webjars/bootstrap/5.1.3/css/bootstrap.min.css'>
</head>
<body class="bg-secondary">
<div class="container">
    <div class="row mt-5 mb-2">
        <div class="col-sm p-0">
            <s:url action="novoAgendas" var="novo"/>
            <a href="${novo}" class="btn btn-success">Nova Agenda</a>
        </div>
    </div>

    <div class="row">
        <table class="table table-light table-striped align-middle">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nome</th>
                    <th>Período Disponível</th>
                    <th class="text-end">Ações</th>
                </tr>
            </thead>
            <tbody>
                <s:iterator value="agendas">
                    <tr>
                        <td>${rowid}</td>
                        <td>${nome}</td>
                        <td>${periodoDisponivel}</td>
                        <td class="text-end">
                            <s:url action="editarAgendas" var="editar">
                                <s:param name="agendaVo.rowid" value="%{rowid}"/>
                            </s:url>
                            <a href="${editar}" class="btn btn-warning text-white">Editar</a>

                            <s:a href="#" class="btn btn-danger btn-excluir" 
                                 data-bs-toggle="modal" data-bs-target="#confirmarExclusao" 
                                 data-rowid="%{rowid}">
                                Excluir
                            </s:a>
                        </td>
                    </tr>
                </s:iterator>
            </tbody>
        </table>
    </div>
</div>

<!-- Modal de exclusão -->
<div class="modal fade" id="confirmarExclusao" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">Confirmação</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Fechar"></button>
            </div>
            <div class="modal-body">
                Tem certeza que deseja excluir esta agenda?
            </div>
            <div class="modal-footer">
                <button class="btn btn-secondary" data-bs-dismiss="modal">Não</button>
				
                <s:url action="excluirAgendas" var="excluir">
                    <s:param name="agendaVo.rowid" value="%{rowid}"/>
                </s:url>
				
                <s:a id="excluir" class="btn btn-primary" style="width: 75px;">Sim</s:a>
				
            </div>
        </div>
    </div>
</div>

	<script src="webjars/bootstrap/5.1.3/js/bootstrap.bundle.min.js"></script>
	<script src="js/ExcluirAgenda.js"></script>
</body>
</html>
