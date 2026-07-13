package playground

object MetricUtils {

  def bpsToMbps(valueInBps: Double): Double = valueInBps / 1_000_000.0

  def isPositive(value: Double): Boolean = value > 0

  def utilizationpercent(trafficBps: Double, capacityBps: Double): Double =
    if(capacityBps <= 0) 0.0
    else trafficBps / capacityBps * 100

  def classifyLoad(utilizationPercentage: Double): String = {
    if (utilizationPercentage < 0) "Nevalidno"
    else if (utilizationPercentage < 40) "Nisko"
    else if (utilizationPercentage < 70) "Srednje"
    else if (utilizationPercentage < 90) "Visoko"
    else "Kriticno"
  }

  def formatMetric(metric: SimpleMetric, capacityBps: Double): String = {
    val valueInMbps = bpsToMbps(metric.value)
    val utilizationPercentage = utilizationpercent(metric.value, capacityBps)
    val loadClassification = classifyLoad(utilizationPercentage)

    f"${metric.device}%-12s | " +
      f"${metric.metric}%-20s | " +
      f"$valueInMbps%8.2f Mbps | " +
      f"$utilizationPercentage%6.2f%% | " +
      s"$loadClassification"
  }

}


