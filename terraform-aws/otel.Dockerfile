FROM otel/opentelemetry-collector-contrib:0.131.0

COPY otel-config.yml /etc/otelcol-contrib/config.yaml

ENTRYPOINT ["/otelcol-contrib"]
CMD ["--config=/etc/otelcol-contrib/config.yaml"]
