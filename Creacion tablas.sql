CREATE TABLE veterinario (
    id_veterinario SERIAL PRIMARY KEY,
	nombre VARCHAR(100) NOT NULL,
	numero_colegiado VARCHAR(10) UNIQUE NOT NULL
);

CREATE TABLE cliente (
    id_cliente SERIAL PRIMARY KEY,
	nombre VARCHAR(100) NOT NULL,
	dni_cliente VARCHAR(9) UNIQUE NOT NULL
);

CREATE TABLE telefono (
	id_telefono SERIAL PRIMARY KEY,
	id_cliente INT NOT NULL,
	numero VARCHAR(15) NOT NULL,
	descripcion VARCHAR(100),
	CONSTRAINT fk_cliente_telefono
		FOREIGN KEY (id_cliente)
		REFERENCES Cliente(id_cliente)
		ON DELETE CASCADE
);

CREATE TABLE mascota (
	id_mascota SERIAL PRIMARY KEY,
	id_cliente INT NOT NULL,
	nombre VARCHAR(20) NOT NULL,
	especie VARCHAR(50) NOT NULL,
	numero_chip VARCHAR(15) UNIQUE,
	CONSTRAINT fk_cliente_mascota
		FOREIGN KEY (id_cliente)
		REFERENCES Cliente(id_cliente)
		ON DELETE CASCADE
);

CREATE TABLE cita (
	id_cita SERIAL PRIMARY KEY,
	fecha DATE NOT NULL,
	motivo VARCHAR(100) NOT NULL,
	id_mascota INT NOT NULL,
	id_veterinario INT,
	CONSTRAINT fk_mascota
		FOREIGN KEY (id_mascota)
		REFERENCES Mascota(id_mascota)
		ON DELETE CASCADE,
	CONSTRAINT fk_veterinario
		FOREIGN KEY (id_veterinario)
		REFERENCES Veterinario (id_veterinario)
		ON DELETE SET NULL
);