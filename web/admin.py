from flask import*
from database import*



admin=Blueprint('admin',__name__)

@admin.route('/admin',methods=['get','post'])
def admin_home():
    if 'log' in session:
        response = make_response(render_template("admin.html"))
    else:
        response = make_response("""
            <script>
                alert('Login again to continue');
                window.location.href = '/';
            </script>
        """)
    
    # Set headers to prevent caching
    response.headers['Cache-Control'] = 'no-cache, no-store, must-revalidate'
    response.headers['Pragma'] = 'no-cache'
    response.headers['Expires'] = '0'
    
    return response
    # return render_template('admin.html')

@admin.route('/managedesignation',methods=['get','post'])
def admin_designation():
    if 'send' in request.form:
        designame=request.form['adddesignation']
        qry1="insert into designation value(null,'%s')"%(designame)
        insert(qry1)

    data={}
    qry="select * from designation"
    res=select(qry)
    if res:
        data['view']=res


    if 'action' in request.args:
        action=request.args['action']
        id=request.args['id']

    else:
        action=None

    if action=='update':
        qry1="select * from designation where designation_id='%s'"%(id)
        res1=select(qry1)
        if res1:
            data['up']=res1

    if action=='delete':
        qry3="delete from designation where designation_id='%s'"%(id)
        delete(qry3)
        return '''<script>alert("deleted successfully");window.location="/managedesignation"</script>'''  
        

    if 'update' in request.form:
        designame=request.form['desig']   

        qry2="update designation set designation_name='%s' where designation_id='%s'"%(designame,id)
        update(qry2)
        return '''<script>alert("updated successfully");window.location="/managedesignation"</script>'''

    

    return render_template('manage_designation.html' ,data=data)

    


@admin.route('/managedepartment',methods=['get','post'])
def admin_department():
    if 'submit' in request.form:
        departmentname=request.form['dname']
        username=request.form['uname']
        password=request.form['password']
        

        qry1="insert into login values(null,'%s','%s','department')"%(username,password)
        res=insert(qry1)
        qry2="insert into department values(null,'%s','%s')"%(res,departmentname)
        insert(qry2)

    data={}
    qry="select * from department"
    res=select(qry)
    if res:
        data['view']=res

    if 'action' in request.args:
        action=request.args['action']
        id=request.args['id']
    else:
        action=None

    if action=='update':
        qry1="select * from department where department_id='%s'"%(id)
        res1=select(qry1)

        if res1:
            data['up']=res1

    if action=='delete':
        qry3="delete from department where department_id='%s'"%(id)
        delete(qry3)
        return '''<script>alert("deleted successfully");window.location="/managedepartment"</script>'''

    if 'update' in request.form:
        departname=request.form['depart']   

        qry2="update department set department_name='%s' where department_id='%s'"%(departname,id)
        update(qry2)
        return '''<script>alert("updated successfully");window.location="/managedepartment"</script>'''
        
    data1={}
    qryo="select * from soldier inner join department using(department_id)"
    reso=select(qryo)
    if reso:
        data1['sol']=reso       
    

    return render_template('managedepartment.html',data=data,data1=data1)

@admin.route('/viewcomplaints',methods=['get','post'])
def admin_complaints():
    data={}
    qry="select * from complaints left join department on complaints.sender_id = department.login_id left join soldier on soldier.login_id=complaints.sender_id inner join login on complaints.sender_id=login.login_id "
    res=select(qry)
    if res:
        data['complaints']=res
    return render_template('viewcomplaints.html',data=data)

@admin.route('/reply',methods=['get','post'])
def reply():
    cid=request.args['id']
    if 'submit' in request.form:
        reply=request.form['reply']
        qry1="update complaints set reply='%s' where complaint_id='%s'"%(reply,cid)
        update(qry1)


    return render_template('reply.html')

@admin.route('/sendnotification',methods=['get','post'])
def admin_sendnotification():
    if 'submit' in request.form:
        title=request.form['title']
        description=request.form['desc']
        qry="insert into notification values(null,'%s','%s',curdate())"%(title,description)
        insert(qry)
        
    return render_template('sendnotification.html')

@admin.route('/')
def home():
    admin=session.get('')
    return render_template("home.html")