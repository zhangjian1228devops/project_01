// This file is auto-generated, don't edit it. Thanks.
package aliyun;
import com.aliyun.rds20140815.models.*;
import com.aliyun.teaopenapi.models.*;

public class RDS_Storage {

    /**
     * 使用AK&SK初始化账号Client
     * @param accessKeyId
     * @param accessKeySecret
     * @return Client
     * @throws Exception
     */
    public static com.aliyun.rds20140815.Client createClient(String accessKeyId, String accessKeySecret) throws Exception {
        Config config = new Config()
                // 您的AccessKey ID
                .setAccessKeyId(accessKeyId)
                // 您的AccessKey Secret
                .setAccessKeySecret(accessKeySecret);
        // 访问的域名
        config.endpoint = "rds.aliyuncs.com";
        return new com.aliyun.rds20140815.Client(config);
    }

    public static void main(String[] args_) throws Exception {
        java.util.List<String> args = java.util.Arrays.asList(args_);
        com.aliyun.rds20140815.Client client = RDS_Storage.createClient("", "");
        ModifyDBInstanceSpecRequest modifyDBInstanceSpecRequest = new ModifyDBInstanceSpecRequest()
                .setDBInstanceId("")
                .setDBInstanceStorage(650)
                .setPayType("Postpaid")
        		.setOwnerAccount("bwgyvemv4v888@aliyun.com");
        // 复制代码运行请自行打印 API 的返回值
        client.modifyDBInstanceSpec(modifyDBInstanceSpecRequest);
    }
}
