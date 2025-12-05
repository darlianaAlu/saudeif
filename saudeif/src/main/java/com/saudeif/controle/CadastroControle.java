package com.saudeif.controle;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.saudeif.dao.CadastroDAO;
import com.saudeif.modelo.Cadastro;

@WebServlet("/publica")
public class CadastroControle extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CadastroDAO cadastroDAO;

    public CadastroControle() {
        super();
        cadastroDAO = new CadastroDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processar(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processar(request, response);
    }

    private void processar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String acao = request.getParameter("acao");
        if (acao == null) acao = "";

        try {
            switch (acao) {

                case "novo":
                    abrirFormulario(request, response);
                    break;

                case "inserir":
                    inserir(request, response);
                    break;

                case "listar":
                    listar(request, response);
                    break;

                case "excluir":
                    excluir(request, response);
                    break;

                default:
                    listar(request, response);
                    break;
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    // === Abrir formulário ===
    private void abrirFormulario(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("publica/publica-novo-cadastro.jsp");
        dispatcher.forward(request, response);
    }

    // === Inserir registro ===
    private void inserir(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {

        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String whatsapp = request.getParameter("whatsapp");
        String mensagem = request.getParameter("mensagem");

        Cadastro cadastro = new Cadastro(nome, email, whatsapp, mensagem);

        cadastroDAO.inserir(cadastro);

        request.setAttribute("mensagem", "Cadastro realizado com sucesso!");
        RequestDispatcher dispatcher =
                request.getRequestDispatcher("publica/publica-novo-cadastro.jsp");
        dispatcher.forward(request, response);
    }

    // === Listar registros ===
    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {

        List<Cadastro> lista = cadastroDAO.listarTodos();
        request.setAttribute("lista", lista);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("publica/publica-lista.jsp");
        dispatcher.forward(request, response);
    }

    // === Excluir registro ===
private void excluir(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		
		long id = Long.parseLong(request.getParameter("id"));
		
		Cadastro cadastro = new Cadastro();
		cadastro.setId(id);
		cadastroDAO.excluir(cadastro);
		
		String path = request.getContextPath() + request.getServletPath() + "?acao=listar";
		response.sendRedirect(path);
		
	}


}
