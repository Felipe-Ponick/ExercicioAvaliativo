	create database AtividadeJackson;

	use AtividadeJackson;

	CREATE TABLE robo (

		id INT PRIMARY KEY,
		nome VARCHAR(100) NOT NULL,
		ataque INT NOT NULL,
		defesa INT NOT NULL,
		energiaAtual INT NOT NULL DEFAULT 100,
		vitorias INT NOT NULL DEFAULT 0,
		derrotas INT NOT NULL DEFAULT 0,
		empates INT NOT NULL DEFAULT 0,
		pontos INT NOT NULL DEFAULT 0,
		combates INT NOT NULL DEFAULT 0,
		tipo VARCHAR(20) NOT NULL,
	 
		CHECK (id >= 0),
		CHECK (ataque BETWEEN 10 AND 30),
		CHECK (defesa BETWEEN 0 AND 20),
		CHECK (energiaAtual BETWEEN 0 AND 100),
		CHECK (vitorias >= 0),
		CHECK (derrotas >= 0),
		CHECK (empates >= 0),
		CHECK (pontos >= 0),
		CHECK (combates >= 0),
		CHECK (tipo IN ('Ofensivo', 'Defensivo', 'Equilibrado'))

	);
	 