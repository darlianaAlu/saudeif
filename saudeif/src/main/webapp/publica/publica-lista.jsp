<%@ page language="java" 
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="com.saudeif.dao.CadastroDAO" %>
<%@ page import="com.saudeif.modelo.Cadastro" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lista de Cadastros</title>

<link 
    href="${pageContext.request.contextPath}/resources/bootstrap-5.1.3-dist/css/bootstrap.min.css" 
    rel="stylesheet">

<script src="${pageContext.request.contextPath}/resources/jquery-3.6.0-dist/jquery-3.6.0.min.js"></script>
<script src="${pageContext.request.contextPath}/resources/bootstrap-5.1.3-dist/js/bootstrap.min.js"></script>

</head>
<body>

<jsp:include page="/publica/header.jsp" />

<div class="container mt-4">

    <h4>Lista de Cadastros</h4>

    <table class="table table-bordered table-striped">
        <thead class="table-success">
            <tr>
                <th>Nome</th>
                <th>Email</th>
                <th>Whatsapp</th>
                <th>Mensagem</th>
                <th>Ações</th>
            </tr>
        </thead>

        <tbody>
            <%
                CadastroDAO dao = new CadastroDAO();
                List<Cadastro> lista = dao.listarTodos();
                for (Cadastro c : lista) {
            %>
            <tr>
                <td><%= c.getNome() %></td>
                <td><%= c.getEmail() %></td>
                <td><%= c.getWhatsapp() %></td>
                <td><%= c.getMensagem() %></td>
                <td>
                    <a href="${pageContext.request.contextPath}/publica?acao=excluir&id=<%= c.getId() %>"
   class="btn btn-danger btn-sm">
    Excluir
</a>

                </td>
            </tr>
            <% } %>
        </tbody>
    </table>

</div>

<jsp:include page="/publica/footer.jsp" />

</body>
</html>
