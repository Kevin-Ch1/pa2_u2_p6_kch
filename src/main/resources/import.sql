INSERT INTO public.estudiante(
	estu_id, 
    estu_nombre, 
    estu_apellido, 
    estu_genero,
    estu_fecha_nacimiento
)VALUES (
    nextval('seq_estudiante'),
    'Kevin', 
    'Chicaiza',
    'M',
    '2004-09-08'
);