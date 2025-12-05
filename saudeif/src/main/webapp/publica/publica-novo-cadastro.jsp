<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cadastro</title>

<link
    href="${pageContext.request.contextPath}/resources/bootstrap-5.1.3-dist/css/bootstrap.min.css"
    rel="stylesheet" />
<script type="text/javascript"
    src="${pageContext.request.contextPath}/resources/jquery-3.6.0-dist/jquery-3.6.0.min.js"></script>
<script type="text/javascript"
    src="${pageContext.request.contextPath}/resources/bootstrap-5.1.3-dist/js/bootstrap.min.js"></script>

</head>
<body>

    <jsp:include page="/publica/header.jsp" />

    <div class="container mt-4">

        <h4>Cadastro</h4>

        <form action="${pageContext.request.contextPath}/publica?acao=inserir"
              method="post"
              class="row g-3">

            <!-- NOME -->
            <div class="col-md-6">
                <label class="form-label">Nome</label>
                <input type="text" name="nome" class="form-control" required>
            </div>

            <!-- EMAIL -->
            <div class="col-md-6">
                <label class="form-label">E-mail</label>
                <input type="email" name="email" class="form-control" required>
            </div>

            <!-- WHATSAPP -->
            <div class="col-md-6">
                <label class="form-label">Whatsapp</label>
                <input type="text" name="whatsapp" class="form-control" required>
            </div>

            <!-- MENSAGEM -->
            <div class="col-md-12">
                <label class="form-label">Mensagem</label>
                <textarea name="mensagem" class="form-control" rows="4" required></textarea>
            </div>

            <!-- BOTÃO -->
            <div class="col-12">
                <button type="submit" class="btn btn-primary">Enviar</button>
            </div>

        </form>

        <!-- MENSAGEM DE SUCESSO -->
        <c:if test="${not empty mensagem}">
            <div class="alert alert-success mt-3">${mensagem}</div>
        </c:if>

    </div>
    <!-- FOOTER -->
    <jsp:include page="/publica/footer.jsp" />

</body>
</html>
