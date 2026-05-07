import requests

# take input from user
a = input("Enter first number: ")
b = input("Enter second number: ")

# choose operation
op = input("Enter operation (add/sub/mul/div): ")

url = f"http://127.0.0.1:5003/result?a={a}&b={b}&op={op}"

response = requests.get(url)

print("Result:", response.text)