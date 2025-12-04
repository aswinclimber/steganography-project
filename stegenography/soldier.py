from flask import*
from database import*

soldier=Blueprint('soldier',__name__)



@soldier.route('/soldier_login')
def soldier_login():
    data={}

    username=request.args['uname']
    password=request.args['pwd']

    qry="select * from login inner join soldier using(login_id) where username='%s' and password='%s'"%(username,password)
    res=select(qry)


    if res:
        data['status']='success'
        data['data']=res
    else:
        data['status']='failed'

    return str(data)






@soldier.route('/soldier_viewprofile')
def soldier_viewprofile():
    data={}

    soldier_loginid=request.args['id']
    

    qry="select * from soldier inner join designation using(designation_id) inner join department using(department_id) where soldier.login_id='%s'"%(soldier_loginid)
    res=select(qry)


    if res:
        data['status']='success'
        data['data']=res
    else:
        data['status']='failed'

    return str(data)

@soldier.route('/send_complaints')
def soldier_sendcomplaints():
    data={}

    soldier_complaint=request.args['compl']
    senderid=request.args['id']

    

    qry="insert into complaints value(null,'%s','%s','pending',curdate())"%(senderid,soldier_complaint)
    res=insert(qry)


    if res:
        data['status']='success'
        
    else:
        data['status']='failed'
    
    data['method']='send'

    return str(data)



@soldier.route('/user_view_complaints')
def user_view_complaints():
    data={}

    senderid=request.args['id']

    

    qry="select * from complaints where sender_id='%s'"%(senderid)
    res=select(qry)


    if res:
        data['status']='success'
        data['data']=res
        
    else:
        data['status']='failed'
    
    data['method']='view'

    return str(data)

@soldier.route('/soldier_viewnotification')
def soldier_viewnotification():
    data={}

    qry="select * from notification"
    res=select(qry)


    if res:
        data['status']='success'
        data['data']=res
        
    else:
        data['status']='failed'
    
    return str(data)

@soldier.route('/soldier_upload_data')
def soldier_upload_data():
    data={}
    soldierid=request.args['id']
    title=request.args['title']
    file=request.args['file']
    qry="insert into upload_data value(null,'%s','%s','%s',curdate())"%(soldierid,title,file)
    res=insert(qry)


    if res:
        data['status']='success'
        
    else:
        data['status']='failed'
    
    return str(data)

@soldier.route('/view_rdata')
def view_rdata():
    data = {}
    try:
        sid = request.args.get('sid')  # Use `.get()` for safety and to handle missing params gracefully
        if not sid:
            data['status'] = 'failed'
            data['message'] = 'Missing soldier_id parameter'
            return jsonify(data)

        # Secure parameterized query
        qry = """
            SELECT * 
            FROM share_data 
            INNER JOIN upload_data USING(u_data_id) 
            INNER JOIN soldier ON upload_data.soldier_id = soldier.soldier_id  
            WHERE share_data.soldier_id = %s
        """%(sid)
        res = select(qry)  # Pass parameters securely

        print(res)  # Debugging log

        if res:
            data['status'] = 'success'
            data['data'] = res
        else:
            data['status'] = 'failed'
            data['message'] = 'No data found'
        
        data['method']='view'

    except Exception as e:
        data['status'] = 'error'
        data['message'] = str(e)

    print(data)  # Debugging log
    return jsonify(data)  # Return proper JSON


@soldier.route('/soldier_viewsharedata')
def soldier_viewsharedata():
    data={}

    sid=request.args['sid']
    qry="SELECT * FROM share_data INNER JOIN upload_data USING(u_data_id) INNER JOIN soldier ON share_data.soldier_id=soldier.soldier_id  WHERE upload_data.soldier_id='%s'"%(sid)
    res=select(qry)

    if res:
        data['status']='success'
        data['data']=res
        
    else:
        data['status']='failed'
    
    return str(data)


@soldier.route('/key_requests')
def key_request():
    data = {}

    sid = request.args.get('sdi')  # Use `.get()` for safety
    qry = "select * from key_request where share_data_id='%s'" % (sid)
    res = select(qry)

    print(res, "///////")  # Debugging log

    if res:
        data['status'] = 'success'
        data['data'] = res
    else:
        data['status'] = 'failed'

    data['method'] = 'view'
    return jsonify(data)  # Return a JSON response


@soldier.route('/key_req')
def key_req():
    data = {}

    sid = request.args.get('sdi')  # Use `.get()` for safety
    qry = "select * from key_request where share_data_id='%s'" % (sid)
    res = select(qry)

    print(res, "///////")  # Debugging log

    if res:
        data['status'] = 'success'
        data['data'] = res
    else:
        data['status'] = 'failed'

    data['method'] = 'view'
    return jsonify(data)  # Return a JSON response


@soldier.route('/send_key')
def send_key():
    data = {}
    try:
        sdi = request.args.get('sdi')  # Use `.get()` for safety
        qry = "select * from share_data inner join upload_data using(u_data_id) where share_data_id='%s'" % (sdi)
        res = select(qry)

        if res:
            k = res[0]['key']
            print(type(k), k)  # Debugging log

            c = "update key_request set key_file='%s', status='Submitted' where share_data_id='%s'" % (k, sdi)
            rr = update(c)

            if rr:
                data['status'] = 'success'
            else:
                data['status'] = 'failed'
        else:
            data['status'] = 'failed'
            data['message'] = 'No matching records found'

        data['method'] = 'send'
        print(data, "//////////")  # Debugging log

    except Exception as e:
        data['status'] = 'error'
        data['message'] = str(e)

    return jsonify(data)  # Return a JSON response

@soldier.route('/request_key')
def request_key():
    data = {}
    sdi = request.args.get('sdi')
    try:
        # Check if the key has already been requested
        z = "select * from key_request where share_data_id='%s'" % (sdi)
        vv = select(z)

        if not vv:
            # Fetch the 'sdi' parameter
              # Use `.get()` for safety

            # Construct the SQL insert command
            c = "insert into key_request values(null, '%s', 'pending', 'pending')" % (sdi)
            
            # Execute the insert command
            rr = insert(c)
            print(rr)
            
            # Check the result of the insert operation
            if rr:
                data['status'] = 'success'
            else:
                data['status'] = 'failed'
        else:
            data['status'] = 'requested'

        data['method'] = 'send'
        print(data, "//////////")  

    except Exception as e:
        # Handle any exceptions
        data['status'] = 'error'
        data['message'] = str(e)
    
    print(data, "///////////")

    # Return a JSON response
    return jsonify(data)
  # Return a JSON response



# from flask import Flask, request, jsonify
# import base64
# import os
# from PIL import Image
# from io import BytesIO



# # Set the directory to save uploaded images
# UPLOAD_FOLDER = 'static/uploads/'
# if not os.path.exists(UPLOAD_FOLDER):
#     os.makedirs(UPLOAD_FOLDER)

# @soldier.route('/upload_data', methods=['POST'])
# def upload_data():
#     try:
#         # Get JSON data from request
#         data = request.get_json()

#         # Extract message, image, and image type from JSON
#         message = data.get('mes')
#         base64_image = data.get('img')
#         img_type = data.get('img_type')

#         if not message or not base64_image:
#             return jsonify({"status": "error", "message": "Missing message or image"}), 400

#         # Decode the base64 image
#         image_data = base64.b64decode(base64_image)
#         image = Image.open(BytesIO(image_data))

#         # Save the image to the uploads directory
#         image_filename = os.path.join(UPLOAD_FOLDER, 'uploaded_image.' + img_type.split('/')[1])  # Use img_type to create the file extension
#         image.save(image_filename)

#         # You can save the message to a file or database if required, for now, it's just printed
#         print("Message received:", message)

#         # Respond with a success message
#         return jsonify({"status": "success", "message": "Data uploaded successfully!"})

#     except Exception as e:
#         # Handle any errors during the upload process
#         return jsonify({"status": "error", "message": str(e)}), 500




import base64
import os
from PIL import Image
from io import BytesIO
import random
import string

# Set the directory to save uploaded images
UPLOAD_FOLDER = 'static/uploads/'
if not os.path.exists(UPLOAD_FOLDER):
    os.makedirs(UPLOAD_FOLDER)



# Helper function to generate a random key
def generate_key(length=16):
    return ''.join(random.choices(string.ascii_letters + string.digits, k=length))

import time
def encode_message(image, message, key):
    # Convert message to binary
    binary_message = ''.join(format(ord(c), '08b') for c in message) + '1111111111111110'  # EOF marker

    # Convert the image to RGB (if not already in RGB format)
    image = image.convert('RGB')
    pixels = image.load()

    # Check if the image is large enough to hide the message
    if len(binary_message) > image.width * image.height * 3:
        raise ValueError("Message is too large to fit in the image")

    # Embed the message into the least significant bits of the image pixels
    data_index = 0
    for y in range(image.height):
        for x in range(image.width):
            if data_index < len(binary_message):
                r, g, b = pixels[x, y]
                
                # Modify the LSB of each color channel to encode the message
                r = r & 0xFE | int(binary_message[data_index])  # Modify LSB of red channel
                data_index += 1
                
                if data_index < len(binary_message):
                    g = g & 0xFE | int(binary_message[data_index])  # Modify LSB of green channel
                    data_index += 1
                
                if data_index < len(binary_message):
                    b = b & 0xFE | int(binary_message[data_index])  # Modify LSB of blue channel
                    data_index += 1
                
                pixels[x, y] = (r, g, b)
            else:
                break

    # Generate a unique filename
    timestamp = int(time.time())
    unique_filename = f"encoded_image_{timestamp}.png"

    # Ensure the upload folder exists
    os.makedirs(UPLOAD_FOLDER, exist_ok=True)

    # Save the image with the hidden message
    encoded_image_path = os.path.join(UPLOAD_FOLDER, unique_filename)
    image.save(encoded_image_path)
    return encoded_image_path

import os
from PIL import Image

def decode_message(image, key):
    image = image.convert('RGB')
    pixels = image.load()

    # Extract the binary data from the LSB of the image pixels
    binary_message = []
    for y in range(image.height):
        for x in range(image.width):
            r, g, b = pixels[x, y]
            binary_message.append(str(r & 1))
            binary_message.append(str(g & 1))
            binary_message.append(str(b & 1))
    
    print("Finished extracting binary data.")

    # Convert binary list to string
    binary_message = ''.join(binary_message)

    # Find the EOF marker to stop decoding
    message_end = binary_message.find('1111111111111110')
    if message_end == -1:
        raise ValueError("Message not found in the image")

    print("EOF marker found at:", message_end)

    # Convert binary string back to text
    binary_message = binary_message[:message_end]
    decoded_message = ''.join(chr(int(binary_message[i:i+8], 2)) for i in range(0, len(binary_message), 8))

    return decoded_message

@soldier.route('/upload_data', methods=['POST'])
def upload_data():
    try:
        # Get JSON data from request
        print("Getting JSON data from request...")
        data = request.get_json()

        # Extract message, image, and image type from JSON
        message = data.get('mes')
        title = data.get('title')
        sid = data.get('sid')
        base64_image = data.get('img')
        img_type = data.get('img_type')
        print(img_type, "//////")

        # Debugging print statement for img_type
        print("Image type provided:", img_type)

        # Validate required fields
        if not message or not base64_image:
            print("Missing message or image")
            return jsonify({"status": "error", "message": "Missing message or image"}), 400

        # Validate image type (optional, if you want to support specific formats)
        if img_type:
            img_extension = img_type.split('/')[-1]
            if img_extension not in ["jpeg", "png"]:
                print("Unsupported image type")
                return jsonify({"status": "error", "message": "Unsupported image type"}), 400
        else:
            print("Missing image type")
            return jsonify({"status": "error", "message": "Missing image type"}), 400

        # Decode the base64 image
        print("Decoding base64 image...")
        image_data = base64.b64decode(base64_image)
        image = Image.open(BytesIO(image_data))

        # Generate a unique key for this image
        print("Generating key...")
        key = generate_key()

        # Encode the message in the image
        print("Encoding message in the image...")
        encoded_image_path = encode_message(image, message, key)

        # Insert the data into the database
        print("Inserting data into the database...")
        query = "INSERT INTO upload_data VALUES (NULL, '%s', '%s', '%s', CURDATE(), '%s')" % (sid, title, encoded_image_path, key)
        insert(query)

        # Respond with the encoded image path and key
        print("Data uploaded and encoded successfully!")
        return jsonify({
            "status": "success",
            "message": "Data uploaded and encoded successfully!",
            "encoded_image": encoded_image_path,
            "key": key  # Send the key to the client for later use in decoding
        })

    except Exception as e:
        # Handle any errors during the upload process
        print("Error:", str(e))
        return jsonify({"status": "error", "message": str(e)}), 500



@soldier.route('/dec', methods=['GET'])
def decode_data():
    try:
        # Extract the key and image path from query parameters
        key = request.args.get('key')
        image_path = request.args.get('file')  # Adjusted to match your query parameter 'file'

        if not key or not image_path:
            return jsonify({"status": "error", "message": "Missing key or image path"}), 400

        # Load the image
        image = Image.open(image_path)

        # Decode the message from the image
        decoded_message = decode_message(image, key)

        print(decoded_message,"///////////")

        # Respond with the decoded message
        return jsonify({
            "status": "success",
            "message": decoded_message
        })

    except Exception as e:
        # Handle any errors during the decoding process
        return jsonify({"status": "error", "message": str(e)}), 500






@soldier.route('/view_up_api')
def view_up_api():
    data={}
    sid=request.args['sid']
    qry="select * from upload_data where soldier_id='%s'"%(sid)
    res=select(qry)

    if res:
        data['status']='success'
        data['data']=res
        
    else:
        data['status']='failed'
    
    return str(data)



@soldier.route('/get_soldiers', methods=['GET'])
def get_soldiers():
    try:
        # Query to get soldier_id and soldier_name
        query = "SELECT soldier_id, soldier_name FROM soldier"
        result = select(query)  # fetch() is a function to execute the query and fetch results
        print(result,"////////")
        
      

        print('complete')

        return jsonify({
            "status": "success",
            "soldiers": result
        })
    
        

    except Exception as e:
        return jsonify({
            "status": "error",
            "message": str(e)
        }), 500


@soldier.route('/share_data', methods=['POST'])  # Use POST instead of GET
def share_data():
    try:
        data = request.get_json()  # Parse the JSON data from the request body

        soldier_id = data.get('soldier_id')
        upid = data.get('upid')

        print(upid, soldier_id, "//////////")  # For debugging purposes

        if not soldier_id or not upid:
            return jsonify({"status": "error", "message": "Missing soldier_id or upid"}), 400

        # Logic to share the data with the selected soldier (e.g., send a notification, etc.)
        z = "insert into share_data values(null, '%s', '%s', curdate())" % (upid, soldier_id)
        xx = insert(z)

        if xx:
            return jsonify({
                "status": "success",
                "message": "Data shared successfully with soldier ID: " + soldier_id
            })
        else:
            return jsonify({
                "status": "error",
                "message": "Data not shared successfully with soldier ID: " + soldier_id
            })

    except Exception as e:
        return jsonify({"status": "error", "message": str(e)}), 500


from PIL import Image
import os

@soldier.route('/decode')
def decode():
    data = {}
    print("///////")
    try:
        sdi = request.args.get('sdi')
        file_path = request.args.get('file')  # Use `.get()` for safety
        key = request.args.get('key')  # Use `.get()` for safety

        if not file_path or not key:
            return jsonify({"status": "error", "message": "Missing key or file path"}), 400
        
        # Ensure the file exists
        if not os.path.exists(file_path):
            return jsonify({"status": "error", "message": "File not found"}), 404

        # Load the image
        image = Image.open(file_path)

        # Convert image to RGB
        image = image.convert('RGB')

        # Decode the message from the image
        res = decode_message(image, key)
        print(res, "////////////")

        if res:
            data['status'] = 'success'
            data['data'] = res
        else:
            data['status'] = 'failed'

        data['method'] = 'view'
        return jsonify(data)

    except Exception as e:
        # Handle any errors during the decoding process
        return jsonify({"status": "error", "message": str(e)}), 500

