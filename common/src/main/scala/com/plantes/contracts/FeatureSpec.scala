package com.plantes.contracts

// FeatureSpec : la liste officielle des 16 features, dans l'ordre.
// Tout le monde utilise cette liste, pour que chaque nombre reste à la même place.
object FeatureSpec {
  val names: Vector[String] = Vector(
    "hsv_h0", "hsv_h1", "hsv_h2", "hsv_h3", "hsv_h4", "hsv_h5", "hsv_h6", "hsv_h7",
    "brown_yellow_ratio", "edge_density",
    "mean_r", "mean_g", "mean_b", "std_r", "std_g", "std_b"
  )
}