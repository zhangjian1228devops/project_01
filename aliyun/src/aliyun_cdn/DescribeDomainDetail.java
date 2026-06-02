package aliyun_cdn;

import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.IAcsClient;
import com.aliyuncs.cdn.model.v20141111.DescribeCdnDomainDetailRequest;
import com.aliyuncs.cdn.model.v20141111.DescribeCdnDomainDetailResponse;
import com.aliyuncs.cdn.model.v20180510.DescribeDomainSrcTopUrlVisitRequest;
import com.aliyuncs.cdn.model.v20180510.DescribeDomainSrcTopUrlVisitResponse;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.exceptions.ServerException;
import com.aliyuncs.profile.DefaultProfile;
import com.google.gson.Gson;

public class DescribeDomainDetail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DefaultProfile profile = DefaultProfile.getProfile("cn-hangzhou", "", "");
        IAcsClient client = new DefaultAcsClient(profile);

        DescribeCdnDomainDetailRequest request = new DescribeCdnDomainDetailRequest();
        request.setDomainName("www.elandrs.com");

        try {
            DescribeCdnDomainDetailResponse response = client.getAcsResponse(request);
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
