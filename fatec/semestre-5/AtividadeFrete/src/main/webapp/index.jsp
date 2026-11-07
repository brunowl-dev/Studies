<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Atividade - Frete JSP</title>
</head>
<body>

    <h1>Simulador de Frete em JSP</h1>
    <h2>Preencha o formulário:</h2>
	<h3>Aluno: Bruno Antonio Wai Lu</h3>
    <br>
    <form action="ServletFrete" method="post">
        <label for="peso">Peso (em kg): </label>
        <input type="number" step="0.01" id="peso" name="txtPeso" required><br>

        <label for="distancia">Distância (em km): </label>
        <input type="number" id="distancia" name="txtDistancia" required><br>

        <label for="modalidade">Modalidade:</label>
        <select name="modalidade" id="caixaModalidade" required>
            <option value="">Selecione uma opção</option>
            <option value="Normal">Normal</option>
            <option value="Expressa">Expressa</option>
        </select>
        <br><br>
        <input type="submit" value="Enviar dados">
    </form>
</body>
</html>