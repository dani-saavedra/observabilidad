output "ecr_service_a" {
  value = aws_ecr_repository.service_a.repository_url
}

output "ecr_service_b" {
  value = aws_ecr_repository.service_b.repository_url
}

output "ecs_cluster" {
  value = aws_ecs_cluster.main.name
}

output "rds_endpoint" {
  value = aws_db_instance.postgres.address
}

output "alb_dns_name" {
  value = aws_lb.main.dns_name
}

output "amp_workspace_endpoint" {
  value = aws_prometheus_workspace.main.prometheus_endpoint
}
