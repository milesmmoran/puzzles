def areYouPlayingBanjo(name: String): String = name.head match {
  case 'R' | 'r' =>
    s"$name plays banjo"
  case _ => s"$name does not play banjo"
}
