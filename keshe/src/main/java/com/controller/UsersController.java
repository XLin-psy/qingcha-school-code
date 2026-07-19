package com.controller;

import cn.hutool.core.bean.BeanUtil;
import com.annotation.IgnoreAuth;
import com.entity.*;
import com.github.pagehelper.PageInfo;
import com.service.*;
import com.util.*;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.*;

/**
 * @ClassName UsersController
 * @Description 用户模块控制层
 */
@RequestMapping("users")
@RestController
public class UsersController {

    @Autowired
    private ChengzhangService chengzhangService;
    @Autowired
    private DxService dxService;
    @Autowired
    private GexingService gexingService;
    @Autowired
    private GonggaoService gonggaoService;
    @Autowired
    private JiajiaoService jiajiaoService;
    @Autowired
    private LeibieService leibieService;
    @Autowired
    private LianjieService lianjieService;
    @Autowired
    private LiuyanService liuyanService;
    @Autowired
    private LunboService lunboService;
    @Autowired
    private PinglunService pinglunService;
    @Autowired
    private ShipinService shipinService;
    @Autowired
    private ShoucangService shoucangService;
    @Autowired
    private UsersService usersService;
    @Autowired
    private YingerService yingerService;
    @Autowired
    private ZoushiService zoushiService;


    //前台-根据条件获取用户列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqian")
    public ApiResponse<Users> manaQian(Users req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Users> usersList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(usersList);
    }

    //前台-根据条件获取我的用户列表分页数据接口
    @RequestMapping("/manamyqian")
    public ApiResponse<Users> manaMyQian(Users req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Users> usersList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(usersList);
    }

    //前台-根据条件获取用户图片列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqiantp")
    public ApiResponse<Users> manaQianTp(Users req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Users> usersList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(usersList);
    }

    //前台-用户详情
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public ApiResponse<Users> detail(@PathVariable("id") Integer id) {
        Users info = usersService.findById(id);
        return ApiResponse.success(info);
    }

    //前台-用户添加接口
    @IgnoreAuth
    @PostMapping("/add")
    public ApiResponse<Integer> add(@RequestBody Users req) {
        if (null == req.getLoginname() || req.getLoginname().equals("")) {
            return ApiResponse.failed("用户名loginname不能为空！");
        }
        //判断用户名loginname是否已存在
        Users instance = new Users();
        instance.setLoginname(req.getLoginname());
        instance = usersService.findOneByEqualTo(instance);
        if (null != instance && (null == req.getId() || req.getId() == 0) || (null != instance && !instance.getId().equals(req.getId()))) {
            return ApiResponse.failed("用户名" + req.getLoginname() + "已存在");
        }
        if (null != req.getLoginpw() && !req.getLoginpw().equals("")) {
            req.setLoginpw(encode.myencode(req.getLoginpw()));
        } else {
            req.setLoginpw(null);
        }
        int result = usersService.saveOrUpdate(req);

        return ApiResponse.success(result);
    }

    //后台-根据条件获取用户管理列表分页数据接口
    @RequestMapping("/mana")
    public ApiResponse<Users> mana(Users req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Users> usersList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(usersList);
    }

    //后台-根据条件获取用户管理我的列表分页数据接口
    @RequestMapping("/manamy")
    public ApiResponse<Users> manaMy(Users req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Users> usersList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(usersList);
    }

    //后台-根据条件获取用户查看列表分页数据接口
    @RequestMapping("/chakan")
    public ApiResponse<Users> chakan(Users req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Users> usersList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(usersList);
    }

    //后台-根据条件获取用户查看我的列表分页数据接口
    @RequestMapping("/chakanmy")
    public ApiResponse<Users> chakanMy(Users req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Users> usersList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(usersList);
    }

    //后台-用户详情
    @RequestMapping("/info/{id}")
    public ApiResponse<Users> info(@PathVariable("id") Integer id) {
        Users info = usersService.findById(id);
        return ApiResponse.success(info);
    }

    //后台-用户添加接口
    @IgnoreAuth
    @PostMapping("/save")
    public ApiResponse<Integer> save(@RequestBody Users req) {
        if (null == req.getLoginname() || req.getLoginname().equals("")) {
            return ApiResponse.failed("用户名loginname不能为空！");
        }
        //判断用户名是否已存在
        Users instance = new Users();
        instance.setLoginname(req.getLoginname());
        instance = usersService.findOneByEqualTo(instance);
        if (null != instance && (null == req.getId() || req.getId() == 0) || (null != instance && !instance.getId().equals(req.getId()))) {
            return ApiResponse.failed("用户名" + req.getLoginname() + "已存在");
        }
        if (null != req.getLoginpw() && !req.getLoginpw().equals("")) {
            req.setLoginpw(encode.myencode(req.getLoginpw()));
        } else {
            req.setLoginpw(null);
        }
        int result = usersService.saveOrUpdate(req);

        return ApiResponse.success(result);
    }

    //后台-用户更新接口
    @PostMapping("/update")
    public ApiResponse<Integer> update(@RequestBody Users req) {
        if (null == req.getLoginname() || req.getLoginname().equals("")) {
            return ApiResponse.failed("用户名loginname不能为空！");
        }
        //判断用户名loginname是否已存在
        Users instance = new Users();
        instance.setLoginname(req.getLoginname());
        instance = usersService.findOneByEqualTo(instance);
        if (null != instance && (null == req.getId() || req.getId() == 0) || (null != instance && !instance.getId().equals(req.getId()))) {
            return ApiResponse.failed("用户名" + req.getLoginname() + "已存在");
        }
        if (null != req.getLoginpw() && !req.getLoginpw().equals("")) {
            req.setLoginpw(encode.myencode(req.getLoginpw()));
        } else {
            req.setLoginpw(null);
        }
        int result = usersService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //用户删除(含批量删除)接口
    @IgnoreAuth
    @RequestMapping("/delete")
    public ApiResponse<Integer> delete(@RequestBody Integer[] ids) {
        int result = 0;
        for (Integer id : ids) {
            result = usersService.deleteById(id);
        }
        return ApiResponse.success(result);
    }

    //用户单条删除接口
    @IgnoreAuth
    @RequestMapping("/deletebyid/{id}")
    public ApiResponse<Integer> deleteById(@PathVariable("id") Integer id) {
        int result = usersService.deleteById(id);
        return ApiResponse.success(result);
    }

    //用户修改接口
    @PostMapping("/set")
    public ApiResponse<Integer> set(@RequestBody Users req) {
//        if (null == req.getLoginname() || req.getLoginname().equals("")) {
//            return ApiResponse.failed("用户名loginname不能为空！");
//        }
        //判断用户名是否已存在
//        Users instance = new Users();
//        instance.setLoginname(req.getLoginname());
//        instance = usersService.findOneByEqualTo(instance);
//        if (null != instance && (null == req.getId() || req.getId() == 0) || (null != instance && !instance.getId().equals(req.getId()))) {
//            return ApiResponse.failed("用户名" + req.getLoginname() + "已存在");
//        }
       if (null != req.getLoginpw() && !req.getLoginpw().equals("")) {
           req.setLoginpw(encode.myencode(req.getLoginpw()));
       } else {
           req.setLoginpw(null);
       }
        int result = usersService.saveOrUpdate(req);

        return ApiResponse.success(result);
    }

    //用户审核接口
    @PostMapping("/shenhe")
    @ResponseBody
    public ApiResponse<Integer> shenhe(@RequestBody Users req){
        if (null != req.getLoginpw() && !req.getLoginpw().equals("")) {
            req.setLoginpw(encode.myencode(req.getLoginpw()));
        } else {
            req.setLoginpw(null);
        }
        int result = usersService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //用户审批接口
    @PostMapping("/shenpi")
    @ResponseBody
    public ApiResponse<Integer> shenpi(@RequestBody Users req){
        if (null != req.getLoginpw() && !req.getLoginpw().equals("")) {
            req.setLoginpw(encode.myencode(req.getLoginpw()));
        } else {
            req.setLoginpw(null);
        }
        int result = usersService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //用户状态修改接口
    @PostMapping("/setzhuangtai")
    @ResponseBody
    public ApiResponse<Integer> setZhuangtai(@RequestBody Users req){
        if (null != req.getLoginpw() && !req.getLoginpw().equals("")) {
            req.setLoginpw(encode.myencode(req.getLoginpw()));
        } else {
            req.setLoginpw(null);
        }
        int result = usersService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //用户支付接口
    @PostMapping("/zhifu")
    @ResponseBody
    public ApiResponse<Integer> zhifu(@RequestBody Users req){
        if (null != req.getLoginpw() && !req.getLoginpw().equals("")) {
            req.setLoginpw(encode.myencode(req.getLoginpw()));
        } else {
            req.setLoginpw(null);
        }
        int result = usersService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //获取当前登陆用户的个人信息
    @RequestMapping("/session")
    public ApiResponse<Users> getCurrUser(HttpServletRequest request) {
        Integer id = (Integer) request.getSession().getAttribute("usersId");
        Users info = usersService.findById(id);
        return ApiResponse.success(info);
    }

    //用户重置密码接口
    @IgnoreAuth
    @RequestMapping("/resetPw")
    public ApiResponse<String> usersResetPw(@RequestBody Users req) {
        Users info = usersService.findOneByEqualTo(req);
        if (null == info || info.getId() == 0) {
            return ApiResponse.failed("请确认您的用户名、姓名和电话是否正确！");
        }
        info.setLoginpw(encode.myencode("000000"));
        usersService.saveOrUpdate(info);
        return ApiResponse.success("您的密码已被重置为000000，如需修改，请登录个人中心操作!");
    }

    //获取所有用户数据接口
    @IgnoreAuth
    @RequestMapping("/all")
    public ApiResponse<Users> usersAll(@RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Users> usersList = usersService.findAll(sortProperty, orderType);
        return ApiResponse.success(usersList);
    }

    //根据条件（字符类型模糊匹配查询）获取用户数据接口
    @IgnoreAuth
    @RequestMapping("/search")
    public ApiResponse<Users> usersSearch(Users req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Users> usersList = usersService.find(req, sortProperty, orderType);
        return ApiResponse.success(usersList);
    }

    //根据条件（字符类型完全匹配查询）获取用户数据接口
    @IgnoreAuth
    @RequestMapping("/searchByEqualTo")
    public ApiResponse<Users> usersSearchByEqualTo(Users req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Users> usersList = usersService.findByEqualTo(req, sortProperty, orderType);
        return ApiResponse.success(usersList);
    }

    //根据条件获取用户表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCount")
    public ApiResponse selectCount(Users req){
        Map<String, Object> params = new HashMap<>();
        setTongjiWhereParams(req, params);
        Integer result = usersService.selectCount(params);
        return ApiResponse.success(result);
    }

    //根据条件获取用户表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSum/{columnName}")
    public ApiResponse selectSum(Users req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        Integer result = usersService.selectSum(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取用户表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroup/{columnName}")
    public ApiResponse selectCountGroup(Users req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = usersService.selectCountGroup(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取用户表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroup/{xColumnName}/{yColumnName}")
    public ApiResponse selectSumGroup(Users req, @PathVariable("xColumnName") String xColumnName,@PathVariable("yColumnName") String yColumnName){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = usersService.selectSumGroup(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取用户表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByDate/{columnName}/{dateType}")
    public ApiResponse selectCountGroupByDate(Users req, @PathVariable("columnName") String columnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = usersService.selectCountGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取用户表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByDate/{xColumnName}/{yColumnName}/{dateType}")
    public ApiResponse selectSumGroupByDate(Users req, @PathVariable("xColumnName") String xColumnName, @PathVariable("yColumnName") String yColumnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = usersService.selectSumGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取用户表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}")
    public ApiResponse selectCountGroupByFatherId(Users req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = usersService.selectCountGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取用户表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}/{columnName}")
    public ApiResponse selectSumGroupByFatherId(Users req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = usersService.selectSumGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //用户数据导出Excel接口
    @IgnoreAuth
    @RequestMapping("/exportExcel")
    public void exportExcel(HttpServletResponse response) throws IOException {
        List<Users> usersList = usersService.findAll();

        String[] headerCellList = {"id", "用户名称","密码","类型","类型名称","姓名","性别","年龄","地址","电话","审核"};
        //excel表头为上面定义的字段注释
        Workbook wb = ExcelUtil.createWorkbook("用户表", headerCellList, usersList, Users.class);
        //注释掉上面一行，解开下面这一行则表示excel表头为字段名称
//        Workbook wb=ExcelUtil.createWorkbook("用户表",null,usersList,Users.class);

        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=export.xlsx");

        // 输出Excel文件到响应流
        OutputStream outputStream = response.getOutputStream();
        wb.write(outputStream);
        outputStream.flush();
    }

    //上传excel文件批量导入用户数据接口
    @IgnoreAuth
    @RequestMapping("/excelImport")
    public ApiResponse<String> excelImport(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ApiResponse.failed(400, "导入的文件不能为空");
        }
        String fileName = file.getOriginalFilename();
        if (!fileName.matches("^.+\\.(?i)(xls)$") && !fileName.matches("^.+\\.(?i)(xlsx)$")) {
            return ApiResponse.failed(400, "导入的文件格式不正确");
        }
        try (InputStream inputStream = file.getInputStream()) {
            Workbook wb = null;
            if (fileName.matches("^.+\\.(?i)(xlsx)$")) {
                //xlsx格式
                wb = new XSSFWorkbook(inputStream);
            } else {
                //xls格式
                wb = new HSSFWorkbook(inputStream);
            }
            if (null != wb) {
                Sheet sheet = wb.getSheetAt(0); // 默认只读取第一个sheet
                if (null != sheet) {
                    List<Map> maps = ExcelUtil.analysisExcel(sheet, Users.class);
                    for (Map map : maps) {
                        Users users = BeanUtil.toBean(map, Users.class);
                        users.setId(null);
                        usersService.saveOrUpdate(users);
                    }
                }
            }
            return ApiResponse.success("批量导入已完成");
        } catch (IOException e) {
            e.printStackTrace();
            return ApiResponse.failed("批量导入出错，请检查excel文件格式是否正确！");
        }
    }

    //按条件查询用户分页数据方法(模糊匹配查询)
    private PageData<Users> getPageList(Users req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Users> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Users> usersList = usersService.findPage(pageWrap);
        return usersList;
    }

    //按条件查询用户分页数据方法(完全匹配查询)
    private PageData<Users> getPageListByEqualTo(Users req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Users> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Users> usersList = usersService.findPageByEqualTo(pageWrap);
        return usersList;
    }

    //获取用户查询数据搜索条件
    private PageWrap<Users> getPageWrap(Users req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Users> pageWrap = new PageWrap<>();
        pageWrap.setModel(req);
        pageWrap.setPageNum(pageNo);
        pageWrap.setPageSize(pageSize);
        PageWrap.SortData sortData = new PageWrap.SortData();
        sortData.setDirection(orderType);
        sortData.setProperty(sortProperty);
        List<PageWrap.SortData> sorts = new ArrayList<>();
        sorts.add(sortData);
        pageWrap.setSorts(sorts);
        return pageWrap;
    }

    private void setTongjiWhereParams(Users instance, Map<String, Object> params) {
        if (null != instance) {
        //用户名称loginname
        if (null != instance.getLoginname() && !instance.getLoginname().equals("")) {
            params.put("loginname", instance.getLoginname());
        }
        //密码loginpw
        if (null != instance.getLoginpw() && !instance.getLoginpw().equals("")) {
            params.put("loginpw", instance.getLoginpw());
        }
        //类型type
        if (null != instance.getType() && !instance.getType().equals("")) {
            params.put("type", instance.getType());
        }
        //类型名称typename
        if (null != instance.getTypename() && !instance.getTypename().equals("")) {
            params.put("typename", instance.getTypename());
        }
        //姓名xingming
        if (null != instance.getXingming() && !instance.getXingming().equals("")) {
            params.put("xingming", instance.getXingming());
        }
        //性别xingbie
        if (null != instance.getXingbie() && !instance.getXingbie().equals("")) {
            params.put("xingbie", instance.getXingbie());
        }
        //年龄nianling
        if (null != instance.getNianling() && !instance.getNianling().equals("")) {
            params.put("nianling", instance.getNianling());
        }
        //地址address
        if (null != instance.getAddress() && !instance.getAddress().equals("")) {
            params.put("address", instance.getAddress());
        }
        //电话dianhua
        if (null != instance.getDianhua() && !instance.getDianhua().equals("")) {
            params.put("dianhua", instance.getDianhua());
        }
        //审核shenhe
        if (null != instance.getShenhe() && !instance.getShenhe().equals("")) {
            params.put("shenhe", instance.getShenhe());
        }

        }
    }

}
