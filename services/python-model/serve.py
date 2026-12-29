from flask import Flask, request, jsonify
import os
import joblib

app = Flask(__name__)

MODEL_PATH = os.getenv("MODEL_PATH", "model.joblib")

# Try loading the model if it exists
model = None
if os.path.exists(MODEL_PATH):
    try:
        model = joblib.load(MODEL_PATH)
        print(f"✅ Loaded model from {MODEL_PATH}")
    except Exception as e:
        print(f"⚠️ Could not load model: {e}")
else:
    print(f"⚠️ Model file not found at {MODEL_PATH}, using dummy predictor")

@app.route("/predict", methods=["POST"])
def predict():
    data = request.get_json(force=True)
    amount = data.get("amount", 0)
    # Simple dummy logic
    prediction = "fraud" if amount > 1000 else "legit"
    return jsonify({"prediction": prediction, "amount": amount})

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000)
