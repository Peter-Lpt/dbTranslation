package stanford;

import edu.stanford.nlp.ling.CoreAnnotations;
import edu.stanford.nlp.ling.CoreLabel;
import edu.stanford.nlp.pipeline.Annotation;
import edu.stanford.nlp.pipeline.StanfordCoreNLP;
import org.junit.Test;

import java.util.List;
import java.util.Properties;

/**
 * 分词测试
 */
public class TokenizerExample {

    @Test
    public void test() {
        // 创建一个默认的StanfordCoreNLP对象
        Properties props = new Properties();
        props.setProperty("annotators", "tokenize");
        StanfordCoreNLP pipeline = new StanfordCoreNLP(props);

        // 输入文本
        String text = "TEMPLATEAPPUSERID";

        // 创建一个空的Annotation对象
        Annotation document = new Annotation(text);

        // 运行所有注解器
        pipeline.annotate(document);

        // 获取分词结果
        List<CoreLabel> tokens = document.get(CoreAnnotations.TokensAnnotation.class);
        for (CoreLabel token : tokens) {
            System.out.println(token.word());
        }
    }
}