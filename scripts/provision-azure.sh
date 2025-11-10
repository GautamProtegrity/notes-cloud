#!/usr/bin/env bash
set -euo pipefail

# Example script to provision Azure resources for the Notes API.
# Customize names, location and sizes before running.

RESOURCE_GROUP="notes-rg"
LOCATION="eastus"
ACR_NAME="notesacr"
AKS_NAME="notes-aks"

echo "Creating resource group $RESOURCE_GROUP in $LOCATION"
az group create -n "$RESOURCE_GROUP" -l "$LOCATION"

echo "Creating Azure Container Registry $ACR_NAME"
az acr create --resource-group "$RESOURCE_GROUP" --name "$ACR_NAME" --sku Standard --admin-enabled false

echo "Creating AKS cluster $AKS_NAME (this may take ~10-15 minutes)"
az aks create \
  --resource-group "$RESOURCE_GROUP" \
  --name "$AKS_NAME" \
  --node-count 2 \
  --enable-managed-identity \
  --generate-ssh-keys \
  --enable-addons monitoring \
  --attach-acr "$ACR_NAME"

echo "Retrieve AKS credentials"
az aks get-credentials --resource-group "$RESOURCE_GROUP" --name "$AKS_NAME"

echo "Done. You can now helm install ingress-nginx and cert-manager and deploy the k8s manifests under k8s/"

echo "To create a Service Principal for GitHub Actions (copy the output JSON and set as AZURE_CREDENTIALS secret):"
echo "az ad sp create-for-rbac --name \"github-cd-sp-notes\" --role Contributor --scopes /subscriptions/<SUBSCRIPTION_ID>/resourceGroups/$RESOURCE_GROUP --sdk-auth"
