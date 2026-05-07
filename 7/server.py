from flask import Flask, request, render_template_string

app = Flask(__name__)



html = '''
<form action="/result">
  A: <input name="a"><br>
  B: <input name="b"><br>
  Operation:
  <select name="op">
    <option value="add">Add</option>
    <option value="sub">Subtract</option>
    <option value="mul">Multiply</option>
    <option value="div">Divide</option>
  </select><br>
  <input type="submit">
</form>
'''

@app.route('/')
def home():
    return render_template_string(html)

@app.route('/result')
def result():
    a = float(request.args.get('a'))
    b = float(request.args.get('b'))
    op = request.args.get('op')
    
    if op == 'add': ans = a + b
    elif op == 'sub': ans = a - b
    elif op == 'mul': ans = a * b
    elif op == 'div': ans = a / b if b != 0 else "Error: divide by zero"
    else: ans = "Unknown operation"
    
    return str(ans)

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5003)