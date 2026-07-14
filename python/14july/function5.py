#counting number of vowels
def count_vowels(str):
    count=0
    for ch in str:
        if ch=="a" or ch=="e" or ch=="i" or ch=="o" or ch=="u" or ch=="A" or ch=="E" or ch=="I" or ch=="O" or ch=="U":
            count=count+1
    return count
str=input("enter string: ")
print("number of vowels are: ",count_vowels(str))