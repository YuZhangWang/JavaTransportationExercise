/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:35:43
 * @link: https://yuzhang.wang/
 */

package main;

public class Aircraft implements Transport
{
    // 计算飞机运输费用
    @Override public void CalculationCost(double Weight, double Mileage)
    {
        if (Mileage <= 500)
        {
            System.out.println(-1);
        }
        else
        {
            System.out.println("飞机运输费用为:" + (Weight * Mileage * 750));
        }
    }
}
