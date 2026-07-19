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
 * @ClassName GexingController
 * @Description 成长计划模块控制层
 */
@RequestMapping("gexing")
@RestController
public class GexingController {

    @Autowired
    private HttpServletRequest request;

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




    //前台-根据条件获取成长计划列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqian")
    public ApiResponse<Gexing> manaQian(Gexing req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Gexing> gexingList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(gexingList);
    }

    //前台-根据条件获取我的成长计划列表分页数据接口
    @RequestMapping("/manamyqian")
    public ApiResponse<Gexing> manaMyQian(Gexing req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Gexing> gexingList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(gexingList);
    }

    //前台-根据条件获取成长计划图片列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqiantp")
    public ApiResponse<Gexing> manaQianTp(Gexing req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Gexing> gexingList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(gexingList);
    }

    //前台-成长计划详情
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public ApiResponse<Gexing> detail(@PathVariable("id") Integer id) {
        Gexing info = gexingService.findById(id);

        return ApiResponse.success(info);
    }

    //前台-成长计划添加接口
    @IgnoreAuth
    @PostMapping("/add")
    public ApiResponse<Integer> add(@RequestBody Gexing req) {
        int result = gexingService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-根据条件获取成长计划管理列表分页数据接口
    @RequestMapping("/mana")
    public ApiResponse<Gexing> mana(Gexing req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Gexing> gexingList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(gexingList);
    }

    //后台-根据条件获取成长计划管理我的列表分页数据接口
    @RequestMapping("/manamy")
    public ApiResponse<Gexing> manaMy(Gexing req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Gexing> gexingList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(gexingList);
    }

    //后台-根据条件获取成长计划查看列表分页数据接口
    @RequestMapping("/chakan")
    public ApiResponse<Gexing> chakan(Gexing req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Gexing> gexingList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(gexingList);
    }

    //后台-根据条件获取成长计划查看我的列表分页数据接口
    @RequestMapping("/chakanmy")
    public ApiResponse<Gexing> chakanMy(Gexing req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Gexing> gexingList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(gexingList);
    }



    //后台-成长计划详情
    @RequestMapping("/info/{id}")
    public ApiResponse<Gexing> info(@PathVariable("id") Integer id) {
        Gexing info = gexingService.findById(id);
        return ApiResponse.success(info);
    }

    //后台-成长计划添加接口
    @PostMapping("/save")
    public ApiResponse<Integer> save(@RequestBody Gexing req) {
        int result = gexingService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-成长计划更新接口
    @PostMapping("/update")
    public ApiResponse<Integer> update(@RequestBody Gexing req) {
        int result = gexingService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //成长计划删除(含批量删除)接口
    @IgnoreAuth
    @RequestMapping("/delete")
    public ApiResponse<Integer> delete(@RequestBody Integer[] ids) {
        int result = 0;
        for (Integer id : ids) {
            result = gexingService.deleteById(id);
        }
        return ApiResponse.success(result);
    }

    //成长计划单条删除接口
    @IgnoreAuth
    @RequestMapping("/deletebyid/{id}")
    public ApiResponse<Integer> deleteById(@PathVariable("id") Integer id) {
        int result = gexingService.deleteById(id);
        return ApiResponse.success(result);
    }

    //成长计划修改接口
    @PostMapping("/set")
    public ApiResponse<Integer> set(@RequestBody Gexing req) {
        int result = gexingService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //成长计划审核接口
    @PostMapping("/shenhe")
    @ResponseBody
    public ApiResponse<Integer> shenhe(@RequestBody Gexing req){
        int result = gexingService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //成长计划审批接口
    @PostMapping("/shenpi")
    @ResponseBody
    public ApiResponse<Integer> shenpi(@RequestBody Gexing req){
        int result = gexingService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //成长计划状态修改接口
    @PostMapping("/setzhuangtai")
    @ResponseBody
    public ApiResponse<Integer> setZhuangtai(@RequestBody Gexing req){
        int result = gexingService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //成长计划支付接口
    @PostMapping("/zhifu")
    @ResponseBody
    public ApiResponse<Integer> zhifu(@RequestBody Gexing req){
        int result = gexingService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //获取所有成长计划数据接口
    @IgnoreAuth
    @RequestMapping("/all")
    public ApiResponse<Gexing> gexingAll(@RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Gexing> gexingList = gexingService.findAll(sortProperty, orderType);
        return ApiResponse.success(gexingList);
    }

    //根据条件（字符类型模糊匹配查询）获取成长计划数据接口
    @IgnoreAuth
    @RequestMapping("/search")
    public ApiResponse<Gexing> gexingSearch(Gexing req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Gexing> gexingList = gexingService.find(req, sortProperty, orderType);
        return ApiResponse.success(gexingList);
    }

    //根据条件（字符类型完全匹配查询）获取成长计划数据接口
    @IgnoreAuth
    @RequestMapping("/searchByEqualTo")
    public ApiResponse<Gexing> gexingSearchByEqualTo(Gexing req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Gexing> gexingList = gexingService.findByEqualTo(req, sortProperty, orderType);
        return ApiResponse.success(gexingList);
    }

    //根据条件获取成长计划表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCount")
    public ApiResponse selectCount(Gexing req){
        Map<String, Object> params = new HashMap<>();
        setTongjiWhereParams(req, params);
        Integer result = gexingService.selectCount(params);
        return ApiResponse.success(result);
    }

    //根据条件获取成长计划表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSum/{columnName}")
    public ApiResponse selectSum(Gexing req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        Integer result = gexingService.selectSum(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取成长计划表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroup/{columnName}")
    public ApiResponse selectCountGroup(Gexing req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = gexingService.selectCountGroup(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取成长计划表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroup/{xColumnName}/{yColumnName}")
    public ApiResponse selectSumGroup(Gexing req, @PathVariable("xColumnName") String xColumnName,@PathVariable("yColumnName") String yColumnName){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = gexingService.selectSumGroup(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取成长计划表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByDate/{columnName}/{dateType}")
    public ApiResponse selectCountGroupByDate(Gexing req, @PathVariable("columnName") String columnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = gexingService.selectCountGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取成长计划表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByDate/{xColumnName}/{yColumnName}/{dateType}")
    public ApiResponse selectSumGroupByDate(Gexing req, @PathVariable("xColumnName") String xColumnName, @PathVariable("yColumnName") String yColumnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = gexingService.selectSumGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取成长计划表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}")
    public ApiResponse selectCountGroupByFatherId(Gexing req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = gexingService.selectCountGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取成长计划表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}/{columnName}")
    public ApiResponse selectSumGroupByFatherId(Gexing req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = gexingService.selectSumGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //成长计划数据导出Excel接口
    @IgnoreAuth
    @RequestMapping("/exportExcel")
    public void exportExcel(HttpServletResponse response) throws IOException {
        List<Gexing> gexingList = gexingService.findAll();

        String[] headerCellList = {"id", "标题","介绍","附件","发表时间","用户"};
        //excel表头为上面定义的字段注释
        Workbook wb = ExcelUtil.createWorkbook("成长计划表", headerCellList, gexingList, Gexing.class);
        //注释掉上面一行，解开下面这一行则表示excel表头为字段名称
//        Workbook wb=ExcelUtil.createWorkbook("成长计划表",null,gexingList,Gexing.class);

        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=export.xlsx");

        // 输出Excel文件到响应流
        OutputStream outputStream = response.getOutputStream();
        wb.write(outputStream);
        outputStream.flush();
    }

    //上传excel文件批量导入成长计划数据接口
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
                    List<Map> maps = ExcelUtil.analysisExcel(sheet, Gexing.class);
                    for (Map map : maps) {
                        Gexing gexing = BeanUtil.toBean(map, Gexing.class);
                        gexing.setId(null);
                        gexingService.saveOrUpdate(gexing);
                    }
                }
            }
            return ApiResponse.success("批量导入已完成");
        } catch (IOException e) {
            e.printStackTrace();
            return ApiResponse.failed("批量导入出错，请检查excel文件格式是否正确！");
        }
    }



    //按条件查询成长计划分页数据方法(模糊匹配查询)
    private PageData<Gexing> getPageList(Gexing req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Gexing> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Gexing> gexingList = gexingService.findPage(pageWrap);
        return gexingList;
    }

    //按条件查询成长计划分页数据方法(完全匹配查询)
    private PageData<Gexing> getPageListByEqualTo(Gexing req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Gexing> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Gexing> gexingList = gexingService.findPageByEqualTo(pageWrap);
        return gexingList;
    }

    //获取成长计划查询数据搜索条件
    private PageWrap<Gexing> getPageWrap(Gexing req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Gexing> pageWrap = new PageWrap<>();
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

    private void setTongjiWhereParams(Gexing instance, Map<String, Object> params) {
        if (null != instance) {
        //标题biaoti
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            params.put("biaoti", instance.getBiaoti());
        }
        //介绍neirong
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            params.put("neirong", instance.getNeirong());
        }
        //附件fujian
        if (null != instance.getFujian() && !instance.getFujian().equals("")) {
            params.put("fujian", instance.getFujian());
        }
        //发表时间shijian
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            params.put("shijian", instance.getShijian());
        }
        //用户usersid
        if (null != instance.getUsersid()) {
            params.put("usersid", instance.getUsersid());
        }

        }
    }

}
