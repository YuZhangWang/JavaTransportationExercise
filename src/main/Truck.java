/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:35:43
 * @link: https://yuzhang.wang/
 */

package main;

public class Truck implements Transport
{
    // 计算卡车运输费用
    @Override public void CalculationCost(double Weight, double Mileage)
    {
        if (Mileage > 1000 || Weight > 60)
        {
            System.out.println(-1);
        }
        else
        {
            System.out.println("卡车运输费用为:" + (Weight * Mileage * 120));
        }
    }
}
