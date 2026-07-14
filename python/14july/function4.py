#reversing given string
def reverse_string(str):
    j=len(str)-1
    reverse=""
    while(j>=0):
        reverse=reverse+str[j]
        j=j-1
    return reverse

str=input("enter string: ")
print("reversed string is: ",reverse_string(str))