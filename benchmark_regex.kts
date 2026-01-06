
import java.util.regex.Pattern

data class LatLng(val latitude: Double, val longitude: Double)

fun parseLineStringOriginal(lineString: String?): List<LatLng> {
    if (lineString.isNullOrEmpty() || !lineString.startsWith("LINESTRING")) return emptyList()
    val coordinates = mutableListOf<LatLng>()
    try {
        val content = lineString.substringAfter('(').substringBeforeLast(')').trim()
        val pairs = content.split(',')
        for (pair in pairs) {
            val lonLat = pair.trim().split(Regex("\\s+"))
            if (lonLat.size == 2) {
                try {
                    val lon = lonLat[0].toDouble()
                    val lat = lonLat[1].toDouble()
                    coordinates.add(LatLng(lat, lon))
                } catch (nfe: NumberFormatException) {
                     // Log.w(TAG, "Could not parse coordinate pair: '$pair'", nfe)
                }
            }
        }
    } catch (e: Exception) {
        // Log.e(TAG, "Failed to parse LINESTRING: $lineString", e)
    }
    return coordinates
}

val WHITESPACE_REGEX = Regex("\\s+")

fun parseLineStringOptimized(lineString: String?): List<LatLng> {
    if (lineString.isNullOrEmpty() || !lineString.startsWith("LINESTRING")) return emptyList()
    val coordinates = mutableListOf<LatLng>()
    try {
        val content = lineString.substringAfter('(').substringBeforeLast(')').trim()
        val pairs = content.split(',')
        for (pair in pairs) {
            val lonLat = pair.trim().split(WHITESPACE_REGEX)
            if (lonLat.size == 2) {
                try {
                    val lon = lonLat[0].toDouble()
                    val lat = lonLat[1].toDouble()
                    coordinates.add(LatLng(lat, lon))
                } catch (nfe: NumberFormatException) {
                     // Log.w(TAG, "Could not parse coordinate pair: '$pair'", nfe)
                }
            }
        }
    } catch (e: Exception) {
        // Log.e(TAG, "Failed to parse LINESTRING: $lineString", e)
    }
    return coordinates
}

// Generate a large LINESTRING
val sb = StringBuilder("LINESTRING(")
for (i in 0 until 1000) {
    if (i > 0) sb.append(", ")
    sb.append("${121.0 + i * 0.001} ${25.0 + i * 0.001}")
}
sb.append(")")
val largeLineString = sb.toString()

// Warmup
println("Warming up...")
for (i in 0 until 100) {
    parseLineStringOriginal(largeLineString)
    parseLineStringOptimized(largeLineString)
}

// Benchmark
val iterations = 1000
println("Benchmarking $iterations iterations...")

val startOriginal = System.nanoTime()
for (i in 0 until iterations) {
    parseLineStringOriginal(largeLineString)
}
val endOriginal = System.nanoTime()
val originalTime = (endOriginal - startOriginal) / 1_000_000.0

val startOptimized = System.nanoTime()
for (i in 0 until iterations) {
    parseLineStringOptimized(largeLineString)
}
val endOptimized = System.nanoTime()
val optimizedTime = (endOptimized - startOptimized) / 1_000_000.0

println("Original time: ${originalTime} ms")
println("Optimized time: ${optimizedTime} ms")
println("Improvement: ${originalTime / optimizedTime}x")
