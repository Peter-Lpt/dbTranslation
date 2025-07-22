package com.qs.db.translation.controller;

import com.qs.db.translation.common.model.DBCommonModel;
import com.qs.db.translation.db.model.DbTableModel;
import com.qs.db.translation.model.DataResponse;
import com.qs.db.translation.model.SuccessResponse;
import com.qs.db.translation.service.DbCommonService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import java.util.List;

/**
 * DB公共控制类
 *
 * @author qs
 */
@Controller
@ResponseBody
public class DbCommonController {

    @Resource
    private DbCommonService dbCommonService;

    /**
     * 查询数据库列表
     */
    @GetMapping("/dbCommon/queryDbList")
    public DataResponse queryDbList() throws Exception {
        List<DBCommonModel> dbList = dbCommonService.queryDbList();
        return new SuccessResponse(dbList);
    }

    /**
     * 查询表列表
     */
    @GetMapping("/dbCommon/queryTableList")
    public DataResponse queryTableList(String dbName) throws Exception {
        List<DbTableModel> tableList = dbCommonService.queryTableList(dbName);
        return new SuccessResponse(tableList);
    }

}
