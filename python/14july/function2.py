#check prime
def check_prime(n):
    prime=False
    for i in range(2,n):
        if (n%i ==0):
            prime=False
            break
        else:
            prime=True
    return prime
        
x=int(input("enter number: "))
print("the number is prime: ",check_prime(x))