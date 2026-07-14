# finding largest element
def largest(a,b,c):
    large=None
    if(a>b and a>c):
        large=a
    elif(b>c):
        large=b
    else:
        large=c
    return large

a=int(input("enter num1: "))
b=int(input("enter num2: "))
c=int(input("enter num3: "))
print("largest number is ",largest(a,b,c))