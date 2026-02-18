from xmlrpc.server import SimpleXMLRPCServer
from xmlrpc.server import SimpleXMLRPCRequestHandler

# Restrict to a specific path.
class RequestHandler(SimpleXMLRPCRequestHandler):
    rpc_paths = ('/RPC2',)

# Define functions at the top level (No indentation needed here)
def add(x, y):
    print("Request: Add")
    return x + y

def subtract(x, y):
    print("Request: Subtract")
    return x - y

if __name__ == '__main__':
    # Create server
    print("Starting server on port 8000...")
    with SimpleXMLRPCServer(('0.0.0.0', 8000),
                            requestHandler=RequestHandler) as server:
        
        # Register the functions
        server.register_function(add, 'add')
        server.register_function(subtract, 'subtract')

        print("RPC Server is ready! Waiting for connection...")
        try:
            server.serve_forever()
        except KeyboardInterrupt:
            print("\nStopping server.")