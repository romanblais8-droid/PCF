package test

import pcf.PCF.main

@main
def test(): Unit =
  test("green0")
  test("green1")
  test("green2")
  test("green3")
  test("green4")
  test("green5")
  test("green6")
  test("green7")
  test("green8")
  test("green9")

def test(file: String): Unit =
  val args = Array("test/" + file + ".pcf", "-v")
  main(args)


