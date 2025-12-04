from flask import*
from database import*

public=Blueprint('public',__name__)

@public.route('/')
def home():
    return render_template('home.html')

@public.route('/login',methods=['get','post'])
def login():
    if 'submit' in request.form:
        username=request.form['uname']
        password=request.form['password']

        qry1="select * from login where username='%s' and password='%s'"%(username,password)
        res1=select(qry1)

        if res1:
            session['log']=res1[0]['login_id']

        if res1[0]['usertype']=='admin':
            return redirect(url_for('admin.admin_home'))
        
        elif res1[0]['usertype']=='department':
            qry="select * from department where login_id='%s'"%(session['log'])
            res=select(qry)
            if res:
                session['dept']=res[0]['department_id']
            return redirect(url_for('department.department_home'))
        
    return render_template('login.html')

@public.route('/logout')
def logout():
    session.clear()
    return redirect('/')
