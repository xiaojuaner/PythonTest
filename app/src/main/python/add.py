# add.py - 两个数相加的简单示例

def add(a, b):
    """返回两个数的和"""
    return a + b


def main():
    """主函数：演示 add 方法的用法"""
    # 示例1：整数相加
    result1 = add(3, 5)
    print(f"3 + 5 = {result1}")

    # 示例2：浮点数相加
    result2 = add(2.5, 1.3)
    print(f"2.5 + 1.3 = {result2}")

    # 示例3：负数相加
    result3 = add(-2, 7)
    print(f"-2 + 7 = {result3}")

    # 示例4：从用户输入获取
    try:
        num1 = float(input("请输入第一个数: "))
        num2 = float(input("请输入第二个数: "))
        result4 = add(num1, num2)
        print(f"{num1} + {num2} = {result4}")
    except ValueError:
        print("输入无效，请输入数字。")


if __name__ == "__main__":
    main()