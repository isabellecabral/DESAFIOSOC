<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><s:text name="label.titulo.pagina.agenda"/></title>
    <link rel='stylesheet' href='webjars/bootstrap/5.1.3/css/bootstrap.min.css'>
</head>
<body class="bg-secondary">
<div class="container">
    <div class="row mt-5 mb-2">
        <div class="col-sm p-0">
			
			<s:if test="#session.successMessage != null">
			    <div class="alert alert-success">
			        <s:property value="#session.successMessage"/>
			    </div>
			    <% session.removeAttribute("successMessage"); %>
			</s:if>

			<s:if test="#session.errorMessage != null">
			    <div class="alert alert-danger">
			        <s:property value="#session.errorMessage"/>
			    </div>
			    <% session.removeAttribute("errorMessage"); %>
			</s:if>
			
			<s:url action="novoAgendas" var="novo"/>
            <a href="${novo}" class="btn btn-success"><s:text name="label.novaAgenda"/></a>
        </div>
    </div>

    <div class="row">
        <table class="table table-light table-striped align-middle">
            <thead>
                <tr>
                    <th><s:text name="label.id"/></th>
                    <th><s:text name="label.nome"/></th>
                    <th><s:text name="label.periodoDisponivel"/></th>
                    <th class="text-end"><s:text name="label.acao"/></th>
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
                            <a href="${editar}" class="btn btn-warning text-white"><s:text name="label.editar"/></a>

                            <s:a href="#" class="btn btn-danger btn-excluir" 
                                 data-bs-toggle="modal" data-bs-target="#confirmarExclusao" 
                                 data-rowid="%{rowid}">
                                <s:text name="label.excluir"/>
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
                <h5 class="modal-title"><s:text name="label.modal.titulo"/></h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Fechar"></button>
            </div>
            <div class="modal-body">
                <s:text name="label.modal.corpo"/>
            </div>
            <div class="modal-footer">
                <button class="btn btn-secondary" data-bs-dismiss="modal"><s:text name="label.nao"/></button>
                
                <s:url action="excluirAgendas" var="excluir">
                    <s:param name="agendaVo.rowid" value="%{rowid}"/>
                </s:url>
                
                <s:a id="excluir" class="btn btn-primary" style="width: 75px;"><s:text name="label.sim"/></s:a>
            </div>
        </div>
    </div>
</div>

<script src="webjars/bootstrap/5.1.3/js/bootstrap.bundle.min.js"></script>
<script src="js/ExcluirAgenda.js"></script>
</body>
</html>
