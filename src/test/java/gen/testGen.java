package gen;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;

import org.beetl.core.Configuration;
import org.beetl.core.GroupTemplate;
import org.beetl.core.Template;
import org.beetl.core.resource.FileResourceLoader;
import org.beetl.core.resource.StringTemplateResourceLoader;
import org.junit.Test;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

/**
 * <pre>
 *  post 请求测试json
 * 	{"dbName":"","tableNames":"APP_ACT_COE_PAL_SHAPE_LINK","templateKey":"tmp","removeSuffix":"APP_ACT_COE_","filterFileNames":"params.txt","paramsInfo":{"appConstant":"PALConstant","unitUpCamelTableName":"PalShapeLink"},"packagePath":"com.actionsoft.apps.coe.pal.pal.shape.link","dbTypes":["db2","dm","mysql","sqlserver","postgresql"]}
 * </pre>
 **/
public class testGen {

	@Test
	public void stringGen() throws IOException {
		// 初始化代码
		StringTemplateResourceLoader resourceLoader = new StringTemplateResourceLoader();
		Configuration cfg = Configuration.defaultConfiguration();
		GroupTemplate gt = new GroupTemplate(resourceLoader, cfg);
		// 获取模板
		Template t = gt.getTemplate("hello,${name}");
		t.binding("name", "beetl");
		//渲染结果
		String str = t.render();
		System.out.println(str);
	}

	@Test
	public void fileGen() throws IOException {
		// 初始化代码
		FileResourceLoader resourceLoader = new FileResourceLoader("src/main/resources");
		Configuration cfg = Configuration.defaultConfiguration();
		GroupTemplate gt = new GroupTemplate(resourceLoader, cfg);
		// 获取模板
		Template t = gt.getTemplate("beetl/template/test/test.java");
		JSONArray fieldInfo = new JSONArray();
		JSONObject field1 = new JSONObject();
		field1.put("upFieldNameUnder", "ID");
		field1.put("upFieldName", "ID");
		JSONObject field2 = new JSONObject();
		field2.put("upFieldNameUnder", "APP_ID");
		field2.put("upFieldName", "APPID");
		fieldInfo.add(field1);
		fieldInfo.add(field2);
		t.binding("name", "12Name");
		t.binding("fieldInfo", fieldInfo);
		t.binding("shortTableName", "PalNoticeCfg");
		t.binding("tableName", "PalNoticeCfg");
		t.binding("allParams", "allParams");
		// 渲染结果
		String str = t.render();
		System.out.println(str);
	}

	@Test
	public void testAlterGen() throws UnsupportedEncodingException {
		JSONObject jsonObject = new JSONObject()
				.fluentPut("", Arrays.asList(""))
				.fluentPut("", Arrays.asList(""));
		String encode = URLEncoder.encode(jsonObject.toJSONString(), "utf-8");
		System.out.println(encode);
	}
}