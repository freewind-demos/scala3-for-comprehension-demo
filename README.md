# Scala3 For Comprehension 示例

## 简介

展示 Scala 3 中 For Comprehension（for 推导式）的用法，它是操作 Monad 的语法糖。

## 基本原理

For comprehension 是操作集合、Option、Either、Try 等 Monad 的简洁语法。编译器会将其转换为 map、flatMap、filter 调用。

## 启动和使用

```bash
scala-cli run .
```

## 教程

### 基本语法

```scala
val result = for
  x <- List(1, 2, 3)
yield x * 2
// 转换为: List(1, 2, 3).map(x => x * 2)
```

### 多个生成器

```scala
for
  x <- List(1, 2, 3)
  y <- List(4, 5)
yield (x, y)
```
相当于嵌套的 flatMap。

### 守卫条件

```scala
for
  x <- List(1, 2, 3, 4, 5)
  if x % 2 == 0
yield x
```
添加 filter 条件。

### 与 Option/Either/Try 配合

For comprehension 可以统一操作不同的 Monad：
- Option: 任何一个是 None，结果就是 None
- Either: 任何一个是 Left，结果就是第一个 Left
- Try: 任何一个是 Failure，结果就是第一个 Failure

## 关键代码详解

```scala
for
  a <- Some(1)
  b <- Some(2)
  c <- Some(3)
yield a + b + c  // Some(6)

for
  a <- Some(1)
  b <- None: Option[Int]
yield a + b  // None
```
Option 的 for comprehension：任何一步是 None，结果就是 None。

```scala
def createUser(name: String, age: Int): Option[User] =
  for
    n <- validateName(name)
    a <- validateAge(age)
  yield User(n, a)
```
使用 for comprehension 组合多个验证函数。
