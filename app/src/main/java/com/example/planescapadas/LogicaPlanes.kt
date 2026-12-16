package com.example.planescapadas

object LogicaPlanes {
    fun esValido(titulo: String, ciudad: String): Boolean {
        // TODO EXAMEN A1
        return titulo.trim().length >= 3 && ciudad.isNotBlank()
    }

    fun filtrar(planes: List<Plan>, consulta: String): List<Plan> {
        // TODO EXAMEN A2
        val texto = consulta.trim()

        if (texto.isEmpty()) {
            return planes
        }

        return planes.filter {
            it.titulo.contains(texto, ignoreCase = true) ||
                    it.ciudad.contains(texto, ignoreCase = true)
        }
    }
}
