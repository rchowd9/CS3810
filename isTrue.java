public static boolean isTrue(int n){
if (n <= 1)
return false;
for (int i = 2; i < n; i++){
if (n % i == 0)
return false;
}
return true;
}
public static int Method(int[] numbers, int startIndex) {
if(startIndex >= numbers.length)
return 0;
if (!isTrue(numbers[startIndex]))
return 1 + Method(numbers, startIndex + 1);
else
return Method(numbers, startIndex + 1);
}
