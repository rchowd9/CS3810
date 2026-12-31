public static int method(int[] data, int n) {
int sum;
if (n <= 0) return 0;
else {
if (data[n-1] % 3 == 0)
sum = method(data, n-1) + 1;
else
sum = method(data, n-1);
return sum;
}
}
