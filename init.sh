# Create resource group
az group create --name java-functions-rg --location westus

# Create a storage account
az storage account create \
  --name javastorage$RANDOM \
  --location westus \
  --resource-group java-functions-rg \
  --sku Standard_LRS

# Create a Function App with Java 17 runtime on Linux
az functionapp create \
  --resource-group java-functions-rg \
  --consumption-plan-location westus \
  --runtime java \
  --functions-version 4 \
  --name java-function-spring-example \
  --os-type linux \
  --runtime-version 17 \
  --storage-account $(az storage account list --resource-group java-functions-rg --query "[0].name" -o tsv)
