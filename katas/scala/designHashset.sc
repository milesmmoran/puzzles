import scala.collection.mutable.HashMap
class MyHashSet() {
  val map                 = HashMap[Int, Boolean]()
  def add(key: Int): Unit = {
    map.update(key, true)
  }

  def remove(key: Int): Unit = {
    map.remove(key)
  }

  def contains(key: Int): Boolean = {
    map.contains(key)
  }
}

// private val map = scala.collection.mutable.HashMap[Int, Boolean]()
// def add(key: Int): Unit = map(key) = true
// def remove(key: Int): Unit = map -= key
// def contains(key: Int): Boolean = map.contains(key)
