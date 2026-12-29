import argparse, joblib, numpy as np
from sklearn.linear_model import LogisticRegression

# Toy featureizer: [amount, hour_sin, hour_cos]
def synth_data(n=5000, seed=42):
    rng = np.random.default_rng(seed)
    amount = rng.gamma(2.0, 50.0, n) # right-skewed
    hour = rng.integers(0, 24, n)
    hour_sin = np.sin(2*np.pi*hour/24)
    hour_cos = np.cos(2*np.pi*hour/24)
    X = np.vstack([amount, hour_sin, hour_cos]).T
    # Fraud label more likely at odd hours + high amounts
    y = ((amount > 150) & (hour % 2 == 1)).astype(int)
    return X, y

def main(out_path):
    X, y = synth_data()
    clf = LogisticRegression(max_iter=200)
    clf.fit(X, y)
    joblib.dump(clf, out_path)
    print(f"saved model to {out_path}")

if __name__ == "__main__":
    ap = argparse.ArgumentParser()
    ap.add_argument("--out", default="model.joblib")
    args = ap.parse_args()
    main(args.out)
