from PIL import Image
import os

def check_image(path):
    img = Image.open(path)
    img = img.convert("RGBA")
    datas = img.getdata()
    
    # Check top-left pixel
    print(f"Top-left pixel: {datas[0]}")
    
    # Check if there are any transparent pixels
    has_transparency = any(item[3] < 255 for item in datas)
    print(f"Has transparency: {has_transparency}")

if __name__ == "__main__":
    check_image(r"c:\Users\Dhruv Tyagi\AndroidStudioProjects\HanumanChalisaApp\app\src\main\res\drawable\parchment_scroll.png")
