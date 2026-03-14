// Scala 3 For Comprehension 示例
@main
def main(): Unit =
  // 基本 for comprehension
  val result = for
    x <- List(1, 2, 3)
  yield x * 2
  println(s"基本: $result")

  // 多个生成器
  val pairs = for
    x <- List(1, 2, 3)
    y <- List(4, 5)
  yield (x, y)
  println(s"多个生成器: $pairs")

  // 带守卫条件
  val evens = for
    x <- List(1, 2, 3, 4, 5)
    if x % 2 == 0
  yield x
  println(s"带守卫: $evens")

  // 嵌套守卫
  val complex = for
    x <- List(1, 2, 3)
    y <- List(1, 2, 3)
    if x != y
    if x + y > 3
  yield (x, y)
  println(s"嵌套守卫: $complex")

  // Option
  val optResult = for
    a <- Some(1)
    b <- Some(2)
    c <- Some(3)
  yield a + b + c
  println(s"Option: $optResult")

  val optNone = for
    a <- Some(1)
    b <- None: Option[Int]
    c <- Some(3)
  yield a + b + c
  println(s"Option with None: $optNone")

  // Either
  val eitherResult = for
    a <- Right(1): Either[String, Int]
    b <- Right(2): Either[String, Int]
  yield a + b
  println(s"Either: $eitherResult")

  val eitherError = for
    a <- Left("错误1"): Either[String, Int]
    b <- Right(2): Either[String, Int]
  yield a + b
  println(s"Either with Error: $eitherError")

  // Try
  import util.Try
  val tryResult = for
    a <- Try(10)
    b <- Try(20)
  yield a + b
  println(s"Try: $tryResult")

  val tryError = for
    a <- Try(10)
    b <- Try(1 / 0)  // 异常
  yield a + b
  println(s"Try with Error: $tryError")

  // 变量绑定
  val bound = for
    x <- List(1, 2, 3)
    doubled = x * 2
    tripled = doubled * 3
  yield tripled
  println(s"变量绑定: $bound")

  // 实际应用: 组合验证
  case class User(name: String, age: Int)

  def validateName(name: String): Option[String] =
    if name.nonEmpty then Some(name) else None

  def validateAge(age: Int): Option[Int] =
    if age > 0 && age < 150 then Some(age) else None

  def createUser(name: String, age: Int): Option[User] =
    for
      n <- validateName(name)
      a <- validateAge(age)
    yield User(n, a)

  println(s"创建用户: ${createUser("Alice", 30)}")
  println(s"创建用户(无效): ${createUser("", 30)}")
