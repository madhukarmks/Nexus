# Kubernetes Deployment

Apply the manifests from this directory in order:

```bash
kubectl apply -f namespace.yaml
kubectl apply -f configmap.yaml
kubectl apply -f secret.example.yaml
kubectl apply -f redis.yaml
kubectl apply -f backend.yaml
kubectl apply -f frontend.yaml
kubectl apply -f ingress.yaml
```

Production environments should replace `secret.example.yaml` with an external secret mechanism such as AWS Secrets Manager + External Secrets Operator.

