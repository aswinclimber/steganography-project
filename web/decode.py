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

# Example usage:
# Path to the encoded image
encoded_image_path = r"static\uploads\1736499196_uHDXsFxj.png"

print("Opening encoded image...")
# Open the encoded image
encoded_image = Image.open(encoded_image_path)
print("Encoded image opened.")

# Manually enter the key
retrieved_key = input("Enter the key: ")

print("Decoding message...")
decoded_message = decode_message(encoded_image, retrieved_key)
print(f"Decoded message: {decoded_message}")
