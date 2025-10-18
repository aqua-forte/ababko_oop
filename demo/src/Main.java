import java.util.Arrays;
import com.stringutils.StringUtils;

public class Main {
    public static void main(String[] args) {
        String str = " 123456789 ";
        StringUtils strr = new StringUtils(str);

        System.out.println(Arrays.toString(strr.split("5")));
    }
}
