package aliyun;

import com.aliyun.tea.*;
import com.aliyun.rds20140815.*;
import com.aliyun.rds20140815.models.*;
import com.aliyun.teaopenapi.*;
import com.aliyun.teaopenapi.models.*;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.exceptions.ServerException;
import com.google.gson.Gson;

public class RDS_ModifyDasInstanceConfig {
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
        // 超时设置，该产品部分接口调用比较慢，请您适当调整超时时间。
        config.readTimeout = 50000;
        config.connectTimeout = 50000;
        return new com.aliyun.rds20140815.Client(config);
    }

    public static void main(String[] args_) throws Exception {
        java.util.List<String> args = java.util.Arrays.asList(args_);
        com.aliyun.rds20140815.Client client = RDS_ModifyDasInstanceConfig.createClient("", "");
        ModifyDasInstanceConfigRequest modifyDasInstanceConfigRequest = new ModifyDasInstanceConfigRequest();
        		modifyDasInstanceConfigRequest.setDBInstanceId("rr-9mq8u8jra3d53m40d");
        		modifyDasInstanceConfigRequest.setStorageAutoScale("Enable");
        		modifyDasInstanceConfigRequest.setStorageThreshold(50);
        		modifyDasInstanceConfigRequest.setStorageUpperBound(1000);
        		String str = "1517584794392294";
        		Long ownerId = Long.parseLong(str);
        		modifyDasInstanceConfigRequest.setOwnerId(ownerId);
        // 复制代码运行请自行打印 API 的返回值        
        try {
        	ModifyDasInstanceConfigResponse response = client.modifyDasInstanceConfig(modifyDasInstanceConfigRequest);
        	System.out.println(new Gson().toJson(response));
        } catch (Exception e) {
        	System.out.println("Msg:"+e.getMessage());
        }
    }
}
