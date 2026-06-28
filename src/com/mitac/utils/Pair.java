package com.mitac.utils;

/**
 * pair class
 * @author LianFei
 *
 * @param <L>: left item type
 * @param <R> : Right item type
 */
public class Pair<L, R>
{
	//left item and right item
	private final L left;
	private final R right;

	//constructor
	public Pair(L left, R right)
	{
		this.left = left;
		this.right = right;
	}

	public L getLeft()
	{
		return left;
	}

	public R getRight()
	{
		return right;
	}

	@Override
	public int hashCode()
	{
		return left.hashCode() ^ right.hashCode();
	}

	@Override
	public boolean equals(Object o)
	{
		if (!(o instanceof Pair)) return false;
		Pair<?,?> pairo = (Pair<?,?>) o;
		return this.left.equals(pairo.getLeft()) && this.right.equals(pairo.getRight());
	}

}