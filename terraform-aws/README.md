# AWS ECS Fargate - Microservices + OpenTelemetry

Este proyecto contiene una base de IaC con Terraform para:

- VPC con subnets públicas y privadas
- ECR para Service A y Service B
- ECS Fargate
- OTel Collector como sidecar
- RDS PostgreSQL
- ECS Service Connect
- Application Load Balancer
- CloudWatch Logs
- AWS X-Ray
- Amazon Managed Service for Prometheus (AMP)
- Container Insights

## Estructura

- `network.tf`: VPC, IGW y subnets
- `security.tf`: Security Groups
- `ecr.tf`: repositorios ECR
- `ecs.tf`: cluster ECS y namespace Service Connect
- `service-a.tf`: task/service A
- `service-b.tf`: task/service B
- `rds.tf`: PostgreSQL
- `alb.tf`: Application Load Balancer
- `logs.tf`: CloudWatch Log Groups
- `otel-config.yml`: configuración OTel
- `prometheus.tf`: AMP
- `iam.tf`: roles IAM

## Importante

Este es un manifiesto base para el laboratorio. Antes de producción se recomienda:

- Secrets Manager para credenciales de RDS.
- NAT Gateway o VPC endpoints para tareas privadas.
- Multi-AZ real para RDS.
- Auto Scaling de ECS.
- HTTPS/ACM en el ALB.
- WAF.
- Versionado de imágenes en ECR.
- Pinning de versiones del OTel Collector.
- Completar el exporter de métricas hacia AMP mediante el mecanismo de remote_write adecuado.
- Configurar el exporter de logs hacia CloudWatch Logs si se requiere que los logs sean enviados explícitamente por OTel; el `awslogs` driver de ECS ya entrega stdout/stderr a CloudWatch.
- Validar la configuración de X-Ray y propagación de contexto con el Java Agent.

## Uso

1. Copiar `terraform.tfvars.example` a `terraform.tfvars`.
2. Ajustar `service_a_image`, `service_b_image` y `db_password`.
3. Ejecutar:

```bash
terraform init
terraform fmt -recursive
terraform validate
terraform plan
terraform apply
```

No subas `terraform.tfvars` con credenciales al repositorio.
