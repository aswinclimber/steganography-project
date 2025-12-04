from flask import*
from database import*

department=Blueprint('department',__name__)

@department.route('/department')
def department_home():
    return render_template('department.html')

@department.route('/managesoldier',methods=['get','post'])
def managesoldier():

    data1={}
    qry="select * from soldier inner join designation using(designation_id) inner join department using(department_id)"
    res=select(qry)
    if res:
        data1['view']=res

    data={}

    a="select * from designation"
    des=select(a)

    b="select * from department"
    dep=select(b)


    data['des']=des
    data['dep']=dep

    if 'submit' in request.form:
        username=request.form['uname']
        password=request.form['pass']
        dep=request.form['dep']
        des=request.form['des']
        soldiername=request.form['soldier']


        a="insert into login values(null,'%s','%s','soldier')"%(username,password)
        id=insert(a)

        b="insert into soldier values(null,'%s','%s','%s','%s')"%(id,dep,soldiername,des)
        insert(b)


    if 'action' in request.args:
        action=request.args['action']
        id=request.args['id']

    else:
        action=None

    if action=='delete':
        qry3="delete from soldier where soldier_id='%s'"%(id)
        delete(qry3)
        return '''<script>alert("deleted successfully");window.location="/managesoldier"</script>'''   

    if action=='update':
        qry="select * from soldier inner join department using(department_id) inner join designation using(designation_id) where soldier_id='%s'"%(id)
        res=select(qry)
        if res:
            data1['up']=res 

    if 'update' in request.form:
        sname=request.form['sname']
        dep=request.form['dep']  
        des=request.form['des']  


        qry2="update soldier set soldier_name='%s',department_id='%s',designation_id='%s' where soldier_id='%s'"%(sname,dep,des,id)
        update(qry2)
        return '''<script>alert("updated successfully");window.location="/managesoldier"</script>'''


       




    return render_template('managesoldier.html',data=data,data1=data1)

@department.route('/sendcomplaints',methods=['get','post'])
def complaints():
    if 'submit' in request.form:
        complaints=request.form['complaints']
        qry="insert into complaints values(null,'%s','%s','pending',curdate())"%(session['log'],complaints)
        insert(qry)
    data2={}
    qry1="select*from complaints"
    res1=select(qry1)
    if res1:
        data2['view']=res1
    
    return render_template('sendcomplaints.html',data2=data2)

@department.route('/viewnotification')
def notification():
    data={}
    qry2="select * from notification"
    res2=select(qry2)
    if res2:
        data['view']=res2
    return render_template('viewnotification.html',data=data)

