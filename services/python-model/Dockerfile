FROM python:3.10-slim
WORKDIR /app
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt
COPY serve.py train.py .
# Pre-train a tiny model on container build so service is ready
RUN python train.py --out model.joblib
EXPOSE 5000
CMD ["python", "serve.py"]
