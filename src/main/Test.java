/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:35:43
 * @link: https://yuzhang.wang/
 */

package main;

public class Test
{
    public static void main(String[] args)
    {
        // 测试卡车运输费用
        Truck Truck = new Truck();
        Truck.CalculationCost(60, 1001);
        Truck.CalculationCost(61, 1000);
        Truck.CalculationCost(60, 1000);
        // 测试火车运输费用
        Train Train = new Train();
        Train.CalculationCost(10, 901);
        Train.CalculationCost(10, 900);
        // 测试飞机运输费用
        Aircraft Aircraft = new Aircraft();
        Aircraft.CalculationCost(10, 500);
        Aircraft.CalculationCost(10, 501);
    }
}
