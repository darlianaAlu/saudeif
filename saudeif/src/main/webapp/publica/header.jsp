<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    
    <!-- Bootstrap -->
    <link rel="stylesheet" 
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body>

<header class="bg-success text-white p-3 d-flex flex-wrap justify-content-between align-items-center">

    <!-- LOGO IFMS -->
    <div class="d-flex align-items-center mb-2 mb-md-0">
        <img src="assets/ifms.png" width="70" alt="Logo IFMS">
    </div>

    <!-- TÍTULO -->
    <h3 class="text-center flex-grow-1 mb-2 mb-md-0">
        <a href="index.jsp" class="text-white text-decoration-none">
            Ambiente Escolar e Saúde Mental — o IF que queremos construir
        </a>
    </h3>

    <!-- MENU DIREITO -->
    <div class="text-end">
        <a href="${pageContext.request.contextPath}/publica?acao=novo" class="btn btn-light me-2">Cadastrar</a>
        <a href="${pageContext.request.contextPath}/publica?acao=listar" class="btn btn-light">Listar</a>
    </div>

</header>
