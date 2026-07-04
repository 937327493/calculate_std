import com.aliyun.oss.HttpMethod;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.model.GeneratePresignedUrlRequest;

import java.net.URL;
import java.util.Date;


public class OssUrl {


    // TODO: 用环境变量或配置文件管理凭证，切勿硬编码提交
    private static String endpoint = System.getenv().getOrDefault("OSS_ENDPOINT", "oss-cn-beijing.aliyuncs.com");
    private static String accessKeyId = System.getenv("OSS_ACCESS_KEY_ID");
    private static String accessKeySecret = System.getenv("OSS_ACCESS_KEY_SECRET");
    private static String bucketName = System.getenv().getOrDefault("OSS_BUCKET", "your-bucket-name");

    public static void main(String[] args) {
        OSS ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);

        String objectName = "测试.txt";

        // 生成签名URL，objectName为上传的文件名，expirationTime为链接过期时间，单位为秒
        GeneratePresignedUrlRequest request = new GeneratePresignedUrlRequest(bucketName, objectName);
        Date expiration = new Date(System.currentTimeMillis() + 3600 * 1000);
        request.setMethod(HttpMethod.PUT);
        request.setExpiration(expiration);
        URL signedUrl = ossClient.generatePresignedUrl(request);

        // 返回签名URL
        System.out.println(signedUrl.toString());
    }
}
