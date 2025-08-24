def bmi(weight: Int, height: Double): String = (weight / (height * height)) match {
  case x if x <= 18.5 => "Underweight"
  case x if x <= 25   => "Normal"
  case x if x <= 30   => "Overweight"
  case _              => "Obese"
}

println(bmi(195, 193))
