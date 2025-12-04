from flask import*
from public import public
from admin import admin
from department import department
from soldier import soldier


app=Flask(__name__)


app.register_blueprint(public)
app.register_blueprint(admin)
app.register_blueprint(department)
app.register_blueprint(soldier)


app.secret_key="wertylkjhv"
app.run(debug=True,host='0.0.0.0')