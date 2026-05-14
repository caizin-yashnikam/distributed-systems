import socket,time

SERVER=("localhost",8080)
BUFFER_SIZE=1024

s=socket.socket()
s.connect(SERVER)

while True:
    try:
        data=s.recv(BUFFER_SIZE).decode()

        if data=="TOKEN":
            print("Token received")
            print("Working on resource...")
            time.sleep(2)

            print("Releasing token\n")
            s.send("TOKEN".encode())

    except:
        break

s.close()

# Assignment 5 - Token Ring Mutual Exclusion | Client
#
# RUN STEPS (from asg5/ folder):
#
# Step 1: Start Server first (Terminal 1)
#    python server.py
#
# Step 2: Start this Client (Terminal 2, 3, ...)
#    python client.py
#
# The first client receives the token automatically.
# Each client holds the token for 2 seconds, then passes it on.