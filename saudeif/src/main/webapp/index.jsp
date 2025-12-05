<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-br">

<head>
    <meta charset="UTF-8">
    <title>Ambiente Escolar e Saúde Mental</title>

    <!-- Bootstrap via CDN -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">

    <!-- jQuery (opcional) -->
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
</head>

<body>

    <!-- HEADER -->
    <jsp:include page="/publica/header.jsp" />

    <div class="container mt-4">

        <h4 class="mb-3">Reflexões sobre Saúde Mental no IFMS</h4>

        <div class="row">
            <div class="col-md-6">
                <h5>Aspectos que geram estresse</h5>
                <p>
                    • Alta carga horária<br>
                    • Falta de espaços de convivência<br>
                    • Pressão por desempenho<br>
                    • Falta de apoio pedagógico<br>
                    (conteúdo com referências científicas)
                </p>
            </div>

            <div class="col-md-6">
                <h5>Propostas de melhorias</h5>
                <p>
                    • Criação de espaços de acolhimento<br>
                    • Ações de mediação de conflitos<br>
                    • Programas de bem-estar<br>
                    • Fortalecimento da escuta ativa<br>
                    (conteúdo com referências científicas)
                </p>
            </div>
        </div>

        <p class="mt-4">
            As sugestões devem ser baseadas em fontes confiáveis, como artigos científicos
            e dados institucionais.<br>
            Em caso de necessidade, procure apoio profissional: CVV (188).
        </p>

    </div>

    <!-- FOOTER -->
    <jsp:include page="/publica/footer.jsp" />

</body>
</html>
