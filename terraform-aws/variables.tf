variable "aws_region" {
  description = "AWS region"
  type        = string
  default     = "us-east-1"
}

variable "project_name" {
  description = "Project name"
  type        = string
  default     = "observability"
}

variable "vpc_cidr" {
  type    = string
  default = "10.20.0.0/16"
}

variable "db_name" {
  type    = string
  default = "service_b"
}

variable "db_username" {
  type    = string
  default = "postgres"
}

variable "db_password" {
  description = "RDS password. Use a secret manager for production."
  type        = string
  sensitive   = true
}

variable "service_a_image" {
  description = "ECR image URI for Service A"
  type        = string
}

variable "service_b_image" {
  description = "ECR image URI for Service B"
  type        = string
}

variable "otel_image" {
  description = "OpenTelemetry Collector image"
  type        = string
  default     = "otel/opentelemetry-collector-contrib:0.131.0"
}
