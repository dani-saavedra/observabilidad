resource "aws_cloudwatch_log_group" "service_a" {
  name              = "/ecs/${var.project_name}/service-a"
  retention_in_days = 7
}

resource "aws_cloudwatch_log_group" "service_b" {
  name              = "/ecs/${var.project_name}/service-b"
  retention_in_days = 7
}

resource "aws_cloudwatch_log_group" "otel" {
  name              = "/ecs/${var.project_name}/otel"
  retention_in_days = 7
}
