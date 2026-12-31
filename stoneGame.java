int stoneGame(int[] stones)
{
  MaxHeap H = new MaxHeap();
  for(int I = 0; I < stones.length; i++)
  {
    H.insert(stones[i]);
  }
  while(H.size() > 1)
  {
    Int x = H.remove();
    Int y = H.remove();
    If(x != y)
    {
      Int z = Math.abs(x-y);
      H.insert(z);
    }
  }
  If(H.size() == 0)
    return 0;
  else
    return H.remove();
}

