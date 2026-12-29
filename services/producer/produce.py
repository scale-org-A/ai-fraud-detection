import os, time, json, random, time
from datetime import datetime
from kafka import KafkaProducer

bootstrap = os.getenv("KAFKA_BOOTSTRAP", "kafka:9092")
topic = os.getenv("TOPIC", "transactions")

producer = KafkaProducer(bootstrap_servers=bootstrap,
                         value_serializer=lambda v: json.dumps(v).encode("utf-8"))

merchants = ["AMZ","WMT","CVS","TGT","UBER","LYFT","AIR"]
devices = ["d1","d2","d3","d42","px9","m11"]

def rand_txn():
    return {
        "amount": round(random.random()*300, 2),
        "merchant": random.choice(merchants),
        "device_id": random.choice(devices),
        "ip": f"10.0.{random.randint(0,255)}.{random.randint(1,254)}",
        "lat": round(37 + random.random()*5, 5),
        "lon": round(-122 + random.random()*5, 5),
        "ts": int(time.time())
    }

print(f"Producing to {bootstrap} topic={topic}")
while True:
    evt = rand_txn()
    producer.send(topic, evt)
    producer.flush()
    time.sleep(1.0)
