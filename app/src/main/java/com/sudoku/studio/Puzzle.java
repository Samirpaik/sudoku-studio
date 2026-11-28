package com.sudoku.studio;
import java.util.*;
public class Puzzle {
 public static boolean valid(int[] a,int p,int n){int r=p/9,c=p%9;for(int i=0;i<81;i++)if(i!=p&&a[i]==n&&(i/9==r||i%9==c||(i/27==r/3&&i%9/3==c/3)))return false;return true;}
 public static int count(int[] a,int limit){int p=-1,best=10;for(int i=0;i<81;i++)if(a[i]==0){int k=0;for(int n=1;n<=9;n++)if(valid(a,i,n))k++;if(k<best){best=k;p=i;}if(k==0)return 0;}if(p<0)return 1;int total=0;for(int n=1;n<=9;n++)if(valid(a,p,n)){a[p]=n;total+=count(a,limit-total);a[p]=0;if(total>=limit)break;}return total;}
 public static int[][] generate(int target){Random rng=new Random();List<Integer> nums=new ArrayList<>(),rows=new ArrayList<>(),cols=new ArrayList<>(),bands=new ArrayList<>(Arrays.asList(0,1,2)),stacks=new ArrayList<>(bands);for(int i=1;i<=9;i++)nums.add(i);Collections.shuffle(nums,rng);Collections.shuffle(bands,rng);Collections.shuffle(stacks,rng);for(int b:bands){List<Integer> x=new ArrayList<>(Arrays.asList(0,1,2));Collections.shuffle(x,rng);for(int i:x)rows.add(b*3+i);}for(int b:stacks){List<Integer> x=new ArrayList<>(Arrays.asList(0,1,2));Collections.shuffle(x,rng);for(int i:x)cols.add(b*3+i);}int[] sol=new int[81];for(int i=0;i<81;i++){int r=rows.get(i/9);sol[i]=nums.get((r*3+r/3+cols.get(i%9))%9);}int[] a=sol.clone();List<Integer> pos=new ArrayList<>();for(int i=0;i<81;i++)pos.add(i);Collections.shuffle(pos,rng);int left=81;for(int p:pos){int old=a[p];a[p]=0;if(count(a,2)!=1)a[p]=old;else if(--left<=target)break;}return new int[][]{a,sol};}
}

