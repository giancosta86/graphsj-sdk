package info.gianlucacosta.graphsj.sdk

import info.gianlucacosta.helios.mathutils.Numbers

/**
 * Text output console
 */
trait OutputConsole {
  /**
   * Prints the string representation of a value
   *
   * @param value
   */
  def write(value: Any)

  /**
   * Prints the string representation of a value, followed by a newline character
   *
   * @param value
   */
  def writeln(value: Any)

  /**
   * Prints a newline character
   */
  def writeln()

  /**
   * Prints out "<description> = <value>", formatting the value as follows:
   *
   * * Double (and Weight): via Numbers.smartString()
   * * Seq: as [A, B, C, ...]
   * * Set: as {A, B, C, ---}
   */
  def writeln(description: String, value: Any): Unit = {
    val formattedValue =
      value match {
        case floating: Double =>
          Numbers.smartString(floating)

        case seq: Seq[_] =>
          seq.mkString(
            start="[",
            sep=", ",
            end="]"
          )

        case set: Set[_] =>
          set
            .toList
            .mkString(
              start="{",
              sep=", ",
              end="}"
            )

        case _ =>
          value.toString
      }

    writeln(s"${description} = ${formattedValue}")
  }

  /**
   * Prints a header
   *
   * @param header The header text
   */
  def writeHeader(header: String): Unit = {
    val headerLine =
      "-" * header.length

    writeln(headerLine)
    writeln(header)
    writeln(headerLine)
  }
}
