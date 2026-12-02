/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:35:43
 * @link: https://yuzhang.wang/
 */

package main;

public class Train implements Transport
{
    // 计算火车运输费用
    @Override public void CalculationCost(double Weight, double Mileage)
    {
        if (Mileage > 900)
        {
            System.out.println("火车运输费用为:" + (Weight * Mileage * 300));
        }
        else
        {
            System.out.println("火车运输费用为:" + (Weight * Mileage * 250));
        }
    }
}
