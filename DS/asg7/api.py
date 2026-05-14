from flask import Flask,request,jsonify

app=Flask(__name__)

@app.route("/<op>",methods=["POST"])
def calc(op):
    a=request.json["a"]
    b=request.json["b"]

    if op=="add": r=a+b
    elif op=="sub": r=a-b
    elif op=="mul": r=a*b
    elif op=="div": r=a/b
    else: return jsonify({"error":"Invalid"})

    return jsonify({"result":r})

app.run(port=5000)

# Assignment 7 - Flask Microservices Calculator | Backend API
#
# INSTALL: pip install flask requests
#
# RUN STEPS (from asg7/ folder):
#
# Step 1: Start this Backend API (Terminal 1)
#    python api.py
#    (Runs on http://127.0.0.1:5000)
#
# Step 2: Start Frontend App (Terminal 2)
#    python app.py
#    (Runs on http://127.0.0.1:3000)
#
# Step 3: Open browser -> http://127.0.0.1:3000