package aliyun_cdn;
import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.IAcsClient;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.exceptions.ServerException;
import com.aliyuncs.profile.DefaultProfile;
import com.google.gson.Gson;
import java.util.*;
import com.aliyuncs.cdn.model.v20180510.*;

public class DescribeHotURL {

    public static void main(String[] args) {
        DefaultProfile profile = DefaultProfile.getProfile("cn-hangzhou", "", "");
        IAcsClient client = new DefaultAcsClient(profile);

        DescribeDomainSrcTopUrlVisitRequest request = new DescribeDomainSrcTopUrlVisitRequest();
        request.setDomainName("www.elandrs.com");
        request.setStartTime("2021-12-01T15:00:00Z");
        request.setEndTime("2021-12-02T14:00:00Z");

        try {
            DescribeDomainSrcTopUrlVisitResponse response = client.getAcsResponse(request);
            System.out.println(new Gson().toJson(response));
        } catch (ServerException e) {
            e.printStackTrace();
        } catch (ClientException e) {
            System.out.println("ErrCode:" + e.getErrCode());
            System.out.println("ErrMsg:" + e.getErrMsg());
            System.out.println("RequestId:" + e.getRequestId());
        }

    }
}
