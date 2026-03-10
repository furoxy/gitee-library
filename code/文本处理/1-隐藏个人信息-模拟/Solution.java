//https://leetcode.cn/problems/masking-personal-information/
class Solution {
    // 不同国家号码长度的前缀格式
    String[] country = {"", "+*-", "+**-", "+***-"};

    public String maskPII(String s) {
        // 检查是否是邮箱
        if (s.contains("@")) {
            return maskEmail(s);
        } else {
            return maskPhone(s);
        }
    }

    // 处理邮箱掩码
    private String maskEmail(String s) {
        // 转小写
        s = s.toLowerCase();
        int atIndex = s.indexOf('@');
        
        // 格式：第一个字符 + "*****" + @前的最后一个字符 + @及后面的部分
        StringBuilder sb = new StringBuilder();
        sb.append(s.charAt(0));  // 第一个字符
        sb.append("*****");      // 五个星号
        sb.append(s.charAt(atIndex - 1));  // @前的最后一个字符
        sb.append(s.substring(atIndex));   // @及后面的域名部分
        
        return sb.toString();
    }

    // 处理电话号码掩码
    private String maskPhone(String s) {
        // 提取数字，不使用正则表达式
        StringBuilder digits = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                digits.append(c);
            }
        }
        
        String phoneDigits = digits.toString();
        int len = phoneDigits.length();
        
        // 获取国家代码前缀
        String countryPrefix = country[len - 10];
        
        // 构建掩码后的电话号码
        StringBuilder result = new StringBuilder();
        result.append(countryPrefix);  // 国家代码部分（可能为空）
        result.append("***-***-");     // 固定掩码
        result.append(phoneDigits.substring(len - 4));  // 最后4位数字
        
        return result.toString();
    }
}