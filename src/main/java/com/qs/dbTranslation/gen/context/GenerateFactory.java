package com.qs.dbTranslation.gen.context;

import java.io.IOException;

import org.beetl.core.Configuration;
import org.beetl.core.GroupTemplate;
import org.beetl.core.Template;
import org.beetl.core.resource.StringTemplateResourceLoader;

/**
 * 生成工厂
 *
 * @author qs
 */
public class GenerateFactory {

	public void test() throws IOException {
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
}
