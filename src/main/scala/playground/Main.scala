package playground

object Main {

  def main(args: Array[String]): Unit = {
    val linkCapacityBps = 1_000_000_000.0

    val measurements = List(
      SimpleMetric("router-1", "network-traffic", 120_000_000, "bps"),
      SimpleMetric("router-2", "network-traffic", 350_000_000, "bps"),
      SimpleMetric("router-3", "network-traffic", 690_000_000, "bps"),
      SimpleMetric("router-4", "network-traffic", 910_000_000, "bps"),
      SimpleMetric("switch-1", "network-traffic", 80_000_000, "bps"),
      SimpleMetric("switch-2", "network-traffic", 420_000_000, "bps"),
      SimpleMetric("switch-3", "network-traffic", 750_000_000, "bps"),
      SimpleMetric("server-1", "network-traffic", 230_000_000, "bps"),
      SimpleMetric("server-2", "network-traffic", 880_000_000, "bps"),
      SimpleMetric("server-3", "network-traffic", 980_000_000, "bps")
    )

    println("IZVEŠTAJ O MREZNOM OPTERECENJU")
    println("=" * 80)

    println(
      f"${"Uredjaj"}%-12s | " +
        f"${"Metrika"}%-20s | " +
        f"${"Vrednost"}%-13s | " +
        f"${"Util."}%-7s | " +
        "Opterecenje"
    )

    println("-" * 80)

    measurements.foreach { measurement =>
      if (MetricUtils.isPositive(measurement.value)) {
        println(
          MetricUtils.formatMetric(
            measurement,
            linkCapacityBps
          )
        )
      } else {
        println(
          s"${measurement.device}: vrednost merenja nije validna."
        )
      }
    }
  }
}
