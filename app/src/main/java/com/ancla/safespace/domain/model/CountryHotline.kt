package com.ancla.safespace.domain.model

data class CountryHotline(
    val code: String,
    val country: String,
    val service: String,
    val number: String,
    val emergencyNumber: String,
    val sourceUrl: String,
    val emergencySourceUrl: String,
    val supportScope: String,
    val emergencyScope: String,
    val reviewedOn: String,
)

/** Recursos revisados en fuentes oficiales. Los demás países pueden guardar un número local. */
object EmergencyHotlines {
    val unconfigured = CountryHotline("UNSET", "Elegir país o continuar sin configurar", "", "", "", "", "", "Sin configurar", "Sin configurar", "")

    val countries = listOf(
        CountryHotline(
            "ES", "España", "Línea 024", "024", "112",
            "https://www.sanidad.gob.es/linea024/home.htm", "https://www.112.es/",
            "Nacional", "Nacional", "2026-12-10",
        ),
        CountryHotline(
            "MX", "México", "Línea de la Vida", "800 911 2000", "911",
            "https://www.gob.mx/conasama/es/articulos/linea-de-la-vida-800-911-2000?idiom=es", "https://www.gob.mx/911/",
            "Nacional", "Nacional", "2026-12-10",
        ),
        CountryHotline(
            "CO", "Colombia", "Línea 106", "106", "123",
            "https://minsalud.gov.co/salud/publica/salud-mental/Paginas/linea-106.aspx", "https://www1.funcionpublica.gov.co/preguntas-frecuentes/-/asset_publisher/sqxafjubsrEu/content/linea-unica-de-emergencias-nacional-123/28585938",
            "Nacional según Minsalud; pueden existir líneas territoriales", "Número único nacional; úsalo donde esté habilitado", "2026-12-10",
        ),
    )

    val custom = CountryHotline("OT", "Otro país / personalizar", "Línea local de ayuda", "", "", "", "", "Configuración manual", "Configuración manual", "")
}
