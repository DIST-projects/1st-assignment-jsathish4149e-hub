import xmlrpc.client

# REPLACE THIS with your Azure VM's Public IP
server_ip = '4.240.102.26'  
port = 8000

print(f"Connecting to {server_ip} on port {port}...")

try:
    proxy = xmlrpc.client.ServerProxy(f'http://{server_ip}:{port}')
    
    # Test Add
    print("Sending: 10 + 20")
    result = proxy.add(10, 20)
    print(f"Result: {result}")

    # Test Subtract
    print("Sending: 50 - 15")
    result = proxy.subtract(50, 15)
    print(f"Result: {result}")

except Exception as e:
    print("Error connecting to server:")
    print(e)