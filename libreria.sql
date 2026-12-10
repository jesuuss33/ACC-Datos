DROP TABLE IF EXISTS libros;
DROP TYPE IF EXISTS datos_edicion;

-- Capacidad objeto-relacional: tipo compuesto
CREATE TYPE datos_edicion AS (
    editorial VARCHAR(255),
    anno      INTEGER
);

CREATE TABLE libros (
    isbn       VARCHAR(20) PRIMARY KEY,
    titulo     VARCHAR(255) NOT NULL,
    autor      VARCHAR(100) NOT NULL,
    edicion    datos_edicion,
    ejemplares INTEGER NOT NULL CHECK (ejemplares >= 0)
);

INSERT INTO libros (isbn, titulo, autor, edicion, ejemplares) VALUES
('978-8437604947', 'Cien años de soledad', 'Gabriel García Márquez', ROW('Editorial Sudamericana', 1967), 5),
('978-8420412146', 'Don Quijote de la Mancha', 'Miguel de Cervantes', ROW('Real Academia Española', 1605), 3),
('978-8478887194', 'El principito', 'Antoine de Saint-Exupéry', ROW('Reynal & Hitchcock', 1943), 10),
('978-8499890944', '1984', 'George Orwell', ROW('Secker & Warburg', 1949), 4),
('978-8491050063', 'Crimen y castigo', 'Fiódor Dostoyevski', ROW('The Russian Messenger', 1866), 2);
