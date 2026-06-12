package com.example.primerproyectodam2026

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class SQLiteHelper(context: Context): SQLiteOpenHelper(context, "clubdeportivo.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        //Tanto los Socios como los No Socios seran registros de Persona, y se los diferenciara por su tipo. tipo ="SOCIO", tipo = "NOSOCIO", evitando tener tablas separadas
        db.execSQL(
            """
            CREATE TABLE Persona(
                idPersona INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT NOT NULL,
                apellido TEXT NOT NULL,
                dni TEXT UNIQUE NOT NULL,
                telefono TEXT,
                tipo TEXT NOT NULL,
                aptoFisico INTEGER DEFAULT 0
            )    
            """
        )
        // la tabla CUOTA servirá para: registrar pagos, conocer los socios con cuotas pendientes y mostrar los vencimientos
        db.execSQL(
            """
            CREATE TABLE Cuota(
                idCuota INTEGER PRIMARY KEY AUTOINCREMENT,
                idPersona INTEGER NOT NULL,
                monto REAL NOT NULL,
                fechaVencimiento TEXT NOT NULL,
                estado TEXT NOT NULL,
                metodoPago TEXT NOT NULL,
                cantidadCuotas INTEGER,
                fechaPago TEXT,
                FOREIGN KEY(idPersona)
                    REFERENCES Persona(idPersona)
            )    
            """
        )
        // La tabla PagoDiario servira para: registrar el ingreso de no socios, y guardar el monto pagado
        db.execSQL(
            /* sql = */ """
            CREATE TABLE PagoDiario(
                idPago INTEGER PRIMARY KEY AUTOINCREMENT,
                idPersona INTEGER NOT NULL,
                fechaPago TEXT NOT NULL,
                metodoPago TEXT NOT NULL,
                importe REAL NOT NULL,
                FOREIGN KEY(idPersona)
                    REFERENCES Persona(idPersona)
            )
            """
        )
        // La tabla Usuario sirve para crear al ADMIN
        db.execSQL(
            """
            CREATE TABLE Usuario(
                idUsuario INTEGER PRIMARY KEY AUTOINCREMENT,
                username TEXT UNIQUE NOT NULL,
                password TEXT NOT NULL,
                idPersona INTEGER,
                rol TEXT NOT NULL,
                FOREIGN KEY(idPersona)
                    REFERENCES Persona(idPersona)
            )
            """
        )

        // Insertamos un usuario directamente en nuestra db
        val valores = ContentValues()

        valores.put("username", "admin")
        valores.put("password", "admin123")
        valores.put("rol", "ADMIN")

        db.insert(
            "Usuario",
            null,
            valores
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        TODO("Not yet implemented")
    }

    //Funcion para insertar persona
    fun insertarPersona(
        nombre: String,
        apellido: String,
        dni: String,
        telefono: String,
        tipo: String,
        aptoFisico: Boolean
    ): Long {
        val db = writableDatabase
        val valores = ContentValues()

        valores.put("nombre", nombre)
        valores.put("apellido", apellido)
        valores.put("dni", dni)
        valores.put("telefono", telefono)
        valores.put("tipo", tipo)
        valores.put("aptoFisico",
            if(aptoFisico) 1 else 0
        )

        return db.insert(
            "Persona",
            null,
            valores
        )
    }

    //Funcion para poder leer los datos de la base de datos
    fun obtenerPersonas(): MutableList<Persona> {
        val lista = mutableListOf<Persona>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM Persona", null)

        if(cursor.moveToFirst()) {
            do{
                val idPersona = cursor.getInt(
                    cursor.getColumnIndexOrThrow("idPersona"))
                val nombre = cursor.getString(
                    cursor.getColumnIndexOrThrow("nombre")
                )
                val apellido = cursor.getString(
                    cursor.getColumnIndexOrThrow("apellido")
                )
                val dni = cursor.getString(
                    cursor.getColumnIndexOrThrow("dni")
                )
                val telefono = cursor.getString(
                    cursor.getColumnIndexOrThrow("telefono")
                )
                val tipo = cursor.getString(
                    cursor.getColumnIndexOrThrow("tipo")
                )
                val aptoFisico = cursor.getInt(cursor.getColumnIndexOrThrow("aptoFisico")
                ) == 1

                lista.add(
                    Persona(
                        idPersona,
                        nombre,
                        apellido,
                        dni,
                        telefono,
                        tipo,
                        aptoFisico
                    )
                )

            } while (cursor.moveToNext())
        }

        cursor.close()

        return lista
    }

    // Al usar una sola tabla 'Persona', para obtener los 'socios' y 'no socios' vamos a filtrar por el campo 'tipo'
    fun obtenerSocios(): MutableList<Persona> {
        val lista = mutableListOf<Persona>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM Persona WHERE tipo = ?",
            arrayOf("SOCIO")
        )
        if (cursor.moveToFirst()) {

            do {

                lista.add(
                    Persona(
                        cursor.getInt(cursor.getColumnIndexOrThrow("idPersona")),
                        cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                        cursor.getString(cursor.getColumnIndexOrThrow("apellido")),
                        cursor.getString(cursor.getColumnIndexOrThrow("dni")),
                        cursor.getString(cursor.getColumnIndexOrThrow("telefono")),
                        cursor.getString(cursor.getColumnIndexOrThrow("tipo")),
                         aptoFisico = cursor.getInt(cursor.getColumnIndexOrThrow("aptoFisico")) == 1
                    )
                )

            } while (cursor.moveToNext())
        }

        cursor.close()

        return lista
    }

    fun obtenerNoSocios(): MutableList<Persona> {

        val lista = mutableListOf<Persona>()
        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM Persona WHERE tipo = ?",
            arrayOf("NOSOCIO")
        )

        if (cursor.moveToFirst()) {

            do {

                lista.add(
                    Persona(
                        cursor.getInt(cursor.getColumnIndexOrThrow("idPersona")),
                        cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                        cursor.getString(cursor.getColumnIndexOrThrow("apellido")),
                        cursor.getString(cursor.getColumnIndexOrThrow("dni")),
                        cursor.getString(cursor.getColumnIndexOrThrow("telefono")),
                        cursor.getString(cursor.getColumnIndexOrThrow("tipo")),
                         aptoFisico = cursor.getInt(cursor.getColumnIndexOrThrow("aptoFisico")) == 1
                    )
                )

            } while (cursor.moveToNext())
        }

        cursor.close()

        return lista
    }

    // Crea un usuario ADMIN
    fun insertarUsuario(
        username: String,
        password: String,
        idPersona: Int?,
        rol: String
    ): Long {

        val db = writableDatabase

        val valores = ContentValues()

        valores.put("username", username)
        valores.put("password", password)

        if(idPersona != null){
            valores.put("idPersona", idPersona)
        }

        valores.put("rol", rol)

        return db.insert(
            "Usuario",
            null,
            valores
        )
    }

    //Funcion para validar si un dni es duplicado
    fun existeDni(dni: String): Boolean {

        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT idPersona FROM Persona WHERE dni = ?",
            arrayOf(dni)
        )

        val existe = cursor.count > 0

        cursor.close()

        return existe
    }

    //Metodo para eliminar Persona
    fun eliminarPersona(idPersona: Int): Int {

        val db = writableDatabase

        return db.delete(
            "Persona",
            "idPersona = ?",
            arrayOf(idPersona.toString())
        )
    }

    //Metodo para obtener persona a traves de su dni
    fun obtenerPersonaPorDni(
        dni: String
    ): Persona? {

        val db = readableDatabase

        val cursor = db.rawQuery(
            """
        SELECT *
        FROM Persona
        WHERE dni = ?
        """,
            arrayOf(dni)
        )

        var persona: Persona? = null

        if(cursor.moveToFirst()){

            persona = Persona(
                idPersona = cursor.getInt(
                    cursor.getColumnIndexOrThrow("idPersona")
                ),
                nombre = cursor.getString(
                    cursor.getColumnIndexOrThrow("nombre")
                ),
                apellido = cursor.getString(
                    cursor.getColumnIndexOrThrow("apellido")
                ),
                dni = cursor.getString(
                    cursor.getColumnIndexOrThrow("dni")
                ),
                telefono = cursor.getString(
                    cursor.getColumnIndexOrThrow("telefono")
                ),
                tipo = cursor.getString(
                    cursor.getColumnIndexOrThrow("tipo")
                ),
                aptoFisico = cursor.getInt(
                    cursor.getColumnIndexOrThrow("aptoFisico")
                ) == 1
            )
        }

        cursor.close()

        return persona
    }

    //Metodo registro de cuota
    fun registrarCuota(
        idPersona: Int,
        monto: Double,
        fechaVencimiento: String,
        metodoPago: String,
        cantidadCuotas: Int
    ): Long {

        val db = writableDatabase

        val valores = ContentValues()

        valores.put("idPersona", idPersona)
        valores.put("monto", monto)
        valores.put("fechaVencimiento", fechaVencimiento)
        valores.put("estado", "PAGADA")
        valores.put("metodoPago", metodoPago)
        valores.put("cantidadCuotas", cantidadCuotas)

        return db.insert(
            "Cuota",
            null,
            valores
        )
    }

    //metodo para registrar un pago diario(nosocio)
    fun registrarPagoDiario(
        idPersona: Int,
        fechaPago: String,
        metodoPago: String,
        importe: Double
    ): Long {

        val db = writableDatabase

        val valores = ContentValues()

        valores.put("idPersona", idPersona)
        valores.put("fechaPago", fechaPago)
        valores.put("metodoPago", metodoPago)
        valores.put("importe", importe)

        return db.insert(
            "PagoDiario",
            null,
            valores
        )
    }

    //Metodo para obtener socios con cuotas vencidas
    fun obtenerCuotasVencidas(): MutableList<CuotaVencida> {

        val lista = mutableListOf<CuotaVencida>()

        val db = readableDatabase

        val cursor = db.rawQuery(
            """
                    SELECT
                        c.idCuota,
                        p.nombre,
                        p.apellido,
                        p.dni,
                        c.fechaVencimiento,
                        c.monto
                    FROM Cuota c
                    INNER JOIN Persona p
                    ON c.idPersona = p.idPersona
                    WHERE c.estado = 'PENDIENTE'
                    AND c.fechaVencimiento <= date('now')
                    """,
            null
        )

        if (cursor.moveToFirst()) {

            do {

                lista.add(
                    CuotaVencida(
                        idCuota = cursor.getInt(0),
                        nombre = cursor.getString(1),
                        apellido = cursor.getString(2),
                        dni = cursor.getString(3),
                        fechaVencimiento = cursor.getString(4),
                        monto = cursor.getDouble(5)
                    )
                )

            } while (cursor.moveToNext())
        }

        cursor.close()

        return lista
    }

    // ESte metodo se crea para poder pagar una cuota vencida desde la lista de cuotas vencidas
    fun pagarCuota(idCuota: Int): Int {

        val db = writableDatabase

        val valores = ContentValues()

        valores.put("estado", "PAGADA")

        return db.update(
            "Cuota",
            valores,
            "idCuota=?",
            arrayOf(idCuota.toString())
        )
    }

    fun generarCuotaPendiente(
        idPersona: Int,
        monto: Double,
        fechaVencimiento: String
    ): Long {

        val db = writableDatabase

        val valores = ContentValues()

        valores.put("idPersona", idPersona)
        valores.put("monto", monto)
        valores.put("fechaVencimiento", fechaVencimiento)
        valores.put("estado", "PENDIENTE")
        valores.put("metodoPago", "")
        valores.put("cantidadCuotas", 0)

        return db.insert(
            "Cuota",
            null,
            valores
        )
    }

    fun actualizarPagoCuota(
        idCuota: Int,
        metodoPago: String,
        cantidadCuotas: Int,
        fechaPago: String
    ): Int {

        val db = writableDatabase

        val valores = ContentValues()

        valores.put("estado", "PAGADA")
        valores.put("metodoPago", metodoPago)
        valores.put("cantidadCuotas", cantidadCuotas)
        valores.put("fechaPago", fechaPago)

        return db.update(
            "Cuota",
            valores,
            "idCuota=?",
            arrayOf(idCuota.toString())
        )
    }

    //Obtencion de personas por ID
    fun obtenerPersonaPorId(
        idPersona: Int
    ): Persona? {

        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM Persona WHERE idPersona = ?",
            arrayOf(idPersona.toString())
        )

        var persona: Persona? = null

        if (cursor.moveToFirst()) {

            persona = Persona(
                cursor.getInt(
                    cursor.getColumnIndexOrThrow("idPersona")
                ),
                cursor.getString(
                    cursor.getColumnIndexOrThrow("nombre")
                ),
                cursor.getString(
                    cursor.getColumnIndexOrThrow("apellido")
                ),
                cursor.getString(
                    cursor.getColumnIndexOrThrow("dni")
                ),
                cursor.getString(
                    cursor.getColumnIndexOrThrow("telefono")
                ),
                cursor.getString(
                    cursor.getColumnIndexOrThrow("tipo")
                ),
                cursor.getInt(
                    cursor.getColumnIndexOrThrow("aptoFisico")
                ) == 1
            )
        }

        cursor.close()

        return persona
    }

    //Metodo para validar un usuario en el login
    fun validarUsuario(
        username: String,
        password: String
    ): Boolean {

        val db = readableDatabase

        val cursor = db.rawQuery(
            """
                SELECT *
                FROM Usuario
                WHERE username = ?
                AND password = ?
            """,
            arrayOf(
                username,
                password
            )
        )

        val existe =
            cursor.moveToFirst()

        cursor.close()

        return existe
    }

    //obtener Usuario
    fun obtenerUsuario(
        username: String,
        password: String
    ): Usuario? {

        val db = readableDatabase

        val cursor = db.rawQuery(
            """
        SELECT *
        FROM Usuario
        WHERE username = ?
        AND password = ?
        """,
            arrayOf(
                username,
                password
            )
        )

        var usuario: Usuario? = null

        if (cursor.moveToFirst()) {

            usuario = Usuario(
                idUsuario = cursor.getInt(
                    cursor.getColumnIndexOrThrow(
                        "idUsuario"
                    )
                ),
                username = cursor.getString(
                    cursor.getColumnIndexOrThrow(
                        "username"
                    )
                ),
                password = cursor.getString(
                    cursor.getColumnIndexOrThrow(
                        "password"
                    )
                ),
                idPersona = if (
                    cursor.isNull(
                        cursor.getColumnIndexOrThrow(
                            "idPersona"
                        )
                    )
                ) null else cursor.getInt(
                    cursor.getColumnIndexOrThrow(
                        "idPersona"
                    )
                ),
                rol = cursor.getString(
                    cursor.getColumnIndexOrThrow(
                        "rol"
                    )
                )
            )
        }

        cursor.close()

        return usuario
    }
}