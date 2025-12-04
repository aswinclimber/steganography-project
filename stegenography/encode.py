import base64
import os
from PIL import Image
from io import BytesIO
import random
import string
import time

# Define folders for uploads and keys
UPLOAD_FOLDER = 'static/uploads/'
KEY_FOLDER = 'static/keys/'
if not os.path.exists(UPLOAD_FOLDER):
    os.makedirs(UPLOAD_FOLDER)
if not os.path.exists(KEY_FOLDER):
    os.makedirs(KEY_FOLDER)

def generate_key(length=16):
    return ''.join(random.choices(string.ascii_letters + string.digits, k=length))

def generate_unique_filename(extension=".png"):
    timestamp = int(time.time())
    random_string = ''.join(random.choices(string.ascii_letters + string.digits, k=8))
    return f"{timestamp}_{random_string}{extension}"

def save_key(encoded_image_path, key):
    # Extract the filename without extension
    filename = os.path.splitext(os.path.basename(encoded_image_path))[0]
    # Save the key to a file named after the encoded image
    key_path = os.path.join(KEY_FOLDER, f"{filename}_key.txt")
    with open(key_path, 'w') as f:
        f.write(key)
    print(f"Key saved at: {key_path}")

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
    unique_filename = generate_unique_filename()

    # Save the image with the hidden message
    encoded_image_path = os.path.join(UPLOAD_FOLDER, unique_filename)
    image.save(encoded_image_path)
    
    # Save the key associated with the encoded image
    save_key(encoded_image_path, key)
    
    return encoded_image_path

# Example usage:
# Path to the input image
image_path = r"C:\Users\Aswin K U\Downloads\668125.jpg"

# Open the image
image = Image.open(image_path)

# Generate a random key
k = generate_key(length=16)

# Message to encode
message = "sgfysgfiysg"

# Encode the message in the image
encoded_image_path = encode_message(image, message, k)
print(f"Encoded image saved at: {encoded_image_path}")
