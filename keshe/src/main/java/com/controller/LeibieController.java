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
 * @ClassName LeibieController
 * @Description 类别模块控制层
 */
@RequestMapping("leibie")
@RestController
public class LeibieController {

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




    //前台-根据条件获取类别列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqian")
    public ApiResponse<Leibie> manaQian(Leibie req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Leibie> leibieList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(leibieList);
    }

    //前台-根据条件获取我的类别列表分页数据接口
    @RequestMapping("/manamyqian")
    public ApiResponse<Leibie> manaMyQian(Leibie req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Leibie> leibieList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(leibieList);
    }

    //前台-根据条件获取类别图片列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqiantp")
    public ApiResponse<Leibie> manaQianTp(Leibie req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Leibie> leibieList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(leibieList);
    }

    //前台-类别详情
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public ApiResponse<Leibie> detail(@PathVariable("id") Integer id) {
        Leibie info = leibieService.findById(id);

        return ApiResponse.success(info);
    }

    //前台-类别添加接口
    @IgnoreAuth
    @PostMapping("/add")
    public ApiResponse<Integer> add(@RequestBody Leibie req) {
        int result = leibieService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-根据条件获取类别管理列表分页数据接口
    @RequestMapping("/mana")
    public ApiResponse<Leibie> mana(Leibie req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Leibie> leibieList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(leibieList);
    }

    //后台-根据条件获取类别管理我的列表分页数据接口
    @RequestMapping("/manamy")
    public ApiResponse<Leibie> manaMy(Leibie req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Leibie> leibieList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(leibieList);
    }

    //后台-根据条件获取类别查看列表分页数据接口
    @RequestMapping("/chakan")
    public ApiResponse<Leibie> chakan(Leibie req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Leibie> leibieList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(leibieList);
    }

    //后台-根据条件获取类别查看我的列表分页数据接口
    @RequestMapping("/chakanmy")
    public ApiResponse<Leibie> chakanMy(Leibie req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Leibie> leibieList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(leibieList);
    }



    //后台-类别详情
    @RequestMapping("/info/{id}")
    public ApiResponse<Leibie> info(@PathVariable("id") Integer id) {
        Leibie info = leibieService.findById(id);
        return ApiResponse.success(info);
    }

    //后台-类别添加接口
    @PostMapping("/save")
    public ApiResponse<Integer> save(@RequestBody Leibie req) {
        int result = leibieService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-类别更新接口
    @PostMapping("/update")
    public ApiResponse<Integer> update(@RequestBody Leibie req) {
        int result = leibieService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //类别删除(含批量删除)接口
    @IgnoreAuth
    @RequestMapping("/delete")
    public ApiResponse<Integer> delete(@RequestBody Integer[] ids) {
        int result = 0;
        for (Integer id : ids) {
            result = leibieService.deleteById(id);
        }
        return ApiResponse.success(result);
    }

    //类别单条删除接口
    @IgnoreAuth
    @RequestMapping("/deletebyid/{id}")
    public ApiResponse<Integer> deleteById(@PathVariable("id") Integer id) {
        int result = leibieService.deleteById(id);
        return ApiResponse.success(result);
    }

    //类别修改接口
    @PostMapping("/set")
    public ApiResponse<Integer> set(@RequestBody Leibie req) {
        int result = leibieService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //类别审核接口
    @PostMapping("/shenhe")
    @ResponseBody
    public ApiResponse<Integer> shenhe(@RequestBody Leibie req){
        int result = leibieService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //类别审批接口
    @PostMapping("/shenpi")
    @ResponseBody
    public ApiResponse<Integer> shenpi(@RequestBody Leibie req){
        int result = leibieService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //类别状态修改接口
    @PostMapping("/setzhuangtai")
    @ResponseBody
    public ApiResponse<Integer> setZhuangtai(@RequestBody Leibie req){
        int result = leibieService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //类别支付接口
    @PostMapping("/zhifu")
    @ResponseBody
    public ApiResponse<Integer> zhifu(@RequestBody Leibie req){
        int result = leibieService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //获取所有类别数据接口
    @IgnoreAuth
    @RequestMapping("/all")
    public ApiResponse<Leibie> leibieAll(@RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Leibie> leibieList = leibieService.findAll(sortProperty, orderType);
        return ApiResponse.success(leibieList);
    }

    //根据条件（字符类型模糊匹配查询）获取类别数据接口
    @IgnoreAuth
    @RequestMapping("/search")
    public ApiResponse<Leibie> leibieSearch(Leibie req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Leibie> leibieList = leibieService.find(req, sortProperty, orderType);
        return ApiResponse.success(leibieList);
    }

    //根据条件（字符类型完全匹配查询）获取类别数据接口
    @IgnoreAuth
    @RequestMapping("/searchByEqualTo")
    public ApiResponse<Leibie> leibieSearchByEqualTo(Leibie req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Leibie> leibieList = leibieService.findByEqualTo(req, sortProperty, orderType);
        return ApiResponse.success(leibieList);
    }

    //根据条件获取类别表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCount")
    public ApiResponse selectCount(Leibie req){
        Map<String, Object> params = new HashMap<>();
        setTongjiWhereParams(req, params);
        Integer result = leibieService.selectCount(params);
        return ApiResponse.success(result);
    }

    //根据条件获取类别表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSum/{columnName}")
    public ApiResponse selectSum(Leibie req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        Integer result = leibieService.selectSum(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取类别表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroup/{columnName}")
    public ApiResponse selectCountGroup(Leibie req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = leibieService.selectCountGroup(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取类别表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroup/{xColumnName}/{yColumnName}")
    public ApiResponse selectSumGroup(Leibie req, @PathVariable("xColumnName") String xColumnName,@PathVariable("yColumnName") String yColumnName){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = leibieService.selectSumGroup(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取类别表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByDate/{columnName}/{dateType}")
    public ApiResponse selectCountGroupByDate(Leibie req, @PathVariable("columnName") String columnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = leibieService.selectCountGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取类别表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByDate/{xColumnName}/{yColumnName}/{dateType}")
    public ApiResponse selectSumGroupByDate(Leibie req, @PathVariable("xColumnName") String xColumnName, @PathVariable("yColumnName") String yColumnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = leibieService.selectSumGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取类别表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}")
    public ApiResponse selectCountGroupByFatherId(Leibie req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = leibieService.selectCountGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取类别表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}/{columnName}")
    public ApiResponse selectSumGroupByFatherId(Leibie req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = leibieService.selectSumGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //类别数据导出Excel接口
    @IgnoreAuth
    @RequestMapping("/exportExcel")
    public void exportExcel(HttpServletResponse response) throws IOException {
        List<Leibie> leibieList = leibieService.findAll();

        String[] headerCellList = {"id", "名称"};
        //excel表头为上面定义的字段注释
        Workbook wb = ExcelUtil.createWorkbook("类别表", headerCellList, leibieList, Leibie.class);
        //注释掉上面一行，解开下面这一行则表示excel表头为字段名称
//        Workbook wb=ExcelUtil.createWorkbook("类别表",null,leibieList,Leibie.class);

        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=export.xlsx");

        // 输出Excel文件到响应流
        OutputStream outputStream = response.getOutputStream();
        wb.write(outputStream);
        outputStream.flush();
    }

    //上传excel文件批量导入类别数据接口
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
                    List<Map> maps = ExcelUtil.analysisExcel(sheet, Leibie.class);
                    for (Map map : maps) {
                        Leibie leibie = BeanUtil.toBean(map, Leibie.class);
                        leibie.setId(null);
                        leibieService.saveOrUpdate(leibie);
                    }
                }
            }
            return ApiResponse.success("批量导入已完成");
        } catch (IOException e) {
            e.printStackTrace();
            return ApiResponse.failed("批量导入出错，请检查excel文件格式是否正确！");
        }
    }



    //按条件查询类别分页数据方法(模糊匹配查询)
    private PageData<Leibie> getPageList(Leibie req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Leibie> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Leibie> leibieList = leibieService.findPage(pageWrap);
        return leibieList;
    }

    //按条件查询类别分页数据方法(完全匹配查询)
    private PageData<Leibie> getPageListByEqualTo(Leibie req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Leibie> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Leibie> leibieList = leibieService.findPageByEqualTo(pageWrap);
        return leibieList;
    }

    //获取类别查询数据搜索条件
    private PageWrap<Leibie> getPageWrap(Leibie req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Leibie> pageWrap = new PageWrap<>();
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

    private void setTongjiWhereParams(Leibie instance, Map<String, Object> params) {
        if (null != instance) {
        //名称mingcheng
        if (null != instance.getMingcheng() && !instance.getMingcheng().equals("")) {
            params.put("mingcheng", instance.getMingcheng());
        }

        }
    }

}
