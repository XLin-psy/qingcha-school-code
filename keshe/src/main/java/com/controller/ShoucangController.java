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
 * @ClassName ShoucangController
 * @Description 收藏模块控制层
 */
@RequestMapping("shoucang")
@RestController
public class ShoucangController {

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




    //前台-根据条件获取收藏列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqian")
    public ApiResponse<Shoucang> manaQian(Shoucang req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Shoucang> shoucangList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(shoucangList);
    }

    //前台-根据条件获取我的收藏列表分页数据接口
    @RequestMapping("/manamyqian")
    public ApiResponse<Shoucang> manaMyQian(Shoucang req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Shoucang> shoucangList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(shoucangList);
    }

    //前台-根据条件获取收藏图片列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqiantp")
    public ApiResponse<Shoucang> manaQianTp(Shoucang req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Shoucang> shoucangList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(shoucangList);
    }

    //前台-收藏详情
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public ApiResponse<Shoucang> detail(@PathVariable("id") Integer id) {
        Shoucang info = shoucangService.findById(id);

        return ApiResponse.success(info);
    }

    //前台-收藏添加接口
    @IgnoreAuth
    @PostMapping("/add")
    public ApiResponse<Integer> add(@RequestBody Shoucang req) {
        int result = shoucangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-根据条件获取收藏管理列表分页数据接口
    @RequestMapping("/mana")
    public ApiResponse<Shoucang> mana(Shoucang req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Shoucang> shoucangList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(shoucangList);
    }

    //后台-根据条件获取收藏管理我的列表分页数据接口
    @RequestMapping("/manamy")
    public ApiResponse<Shoucang> manaMy(Shoucang req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Shoucang> shoucangList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(shoucangList);
    }

    //后台-根据条件获取收藏查看列表分页数据接口
    @RequestMapping("/chakan")
    public ApiResponse<Shoucang> chakan(Shoucang req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Shoucang> shoucangList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(shoucangList);
    }

    //后台-根据条件获取收藏查看我的列表分页数据接口
    @RequestMapping("/chakanmy")
    public ApiResponse<Shoucang> chakanMy(Shoucang req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Shoucang> shoucangList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(shoucangList);
    }



    //后台-收藏详情
    @RequestMapping("/info/{id}")
    public ApiResponse<Shoucang> info(@PathVariable("id") Integer id) {
        Shoucang info = shoucangService.findById(id);
        return ApiResponse.success(info);
    }

    //后台-收藏添加接口
    @PostMapping("/save")
    public ApiResponse<Integer> save(@RequestBody Shoucang req) {
        int result = shoucangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-收藏更新接口
    @PostMapping("/update")
    public ApiResponse<Integer> update(@RequestBody Shoucang req) {
        int result = shoucangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //收藏删除(含批量删除)接口
    @IgnoreAuth
    @RequestMapping("/delete")
    public ApiResponse<Integer> delete(@RequestBody Integer[] ids) {
        int result = 0;
        for (Integer id : ids) {
            result = shoucangService.deleteById(id);
        }
        return ApiResponse.success(result);
    }

    //收藏单条删除接口
    @IgnoreAuth
    @RequestMapping("/deletebyid/{id}")
    public ApiResponse<Integer> deleteById(@PathVariable("id") Integer id) {
        int result = shoucangService.deleteById(id);
        return ApiResponse.success(result);
    }

    //收藏修改接口
    @PostMapping("/set")
    public ApiResponse<Integer> set(@RequestBody Shoucang req) {
        int result = shoucangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //收藏审核接口
    @PostMapping("/shenhe")
    @ResponseBody
    public ApiResponse<Integer> shenhe(@RequestBody Shoucang req){
        int result = shoucangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //收藏审批接口
    @PostMapping("/shenpi")
    @ResponseBody
    public ApiResponse<Integer> shenpi(@RequestBody Shoucang req){
        int result = shoucangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //收藏状态修改接口
    @PostMapping("/setzhuangtai")
    @ResponseBody
    public ApiResponse<Integer> setZhuangtai(@RequestBody Shoucang req){
        int result = shoucangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //收藏支付接口
    @PostMapping("/zhifu")
    @ResponseBody
    public ApiResponse<Integer> zhifu(@RequestBody Shoucang req){
        int result = shoucangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //获取所有收藏数据接口
    @IgnoreAuth
    @RequestMapping("/all")
    public ApiResponse<Shoucang> shoucangAll(@RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Shoucang> shoucangList = shoucangService.findAll(sortProperty, orderType);
        return ApiResponse.success(shoucangList);
    }

    //根据条件（字符类型模糊匹配查询）获取收藏数据接口
    @IgnoreAuth
    @RequestMapping("/search")
    public ApiResponse<Shoucang> shoucangSearch(Shoucang req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Shoucang> shoucangList = shoucangService.find(req, sortProperty, orderType);
        return ApiResponse.success(shoucangList);
    }

    //根据条件（字符类型完全匹配查询）获取收藏数据接口
    @IgnoreAuth
    @RequestMapping("/searchByEqualTo")
    public ApiResponse<Shoucang> shoucangSearchByEqualTo(Shoucang req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Shoucang> shoucangList = shoucangService.findByEqualTo(req, sortProperty, orderType);
        return ApiResponse.success(shoucangList);
    }

    //根据条件获取收藏表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCount")
    public ApiResponse selectCount(Shoucang req){
        Map<String, Object> params = new HashMap<>();
        setTongjiWhereParams(req, params);
        Integer result = shoucangService.selectCount(params);
        return ApiResponse.success(result);
    }

    //根据条件获取收藏表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSum/{columnName}")
    public ApiResponse selectSum(Shoucang req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        Integer result = shoucangService.selectSum(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取收藏表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroup/{columnName}")
    public ApiResponse selectCountGroup(Shoucang req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = shoucangService.selectCountGroup(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取收藏表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroup/{xColumnName}/{yColumnName}")
    public ApiResponse selectSumGroup(Shoucang req, @PathVariable("xColumnName") String xColumnName,@PathVariable("yColumnName") String yColumnName){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = shoucangService.selectSumGroup(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取收藏表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByDate/{columnName}/{dateType}")
    public ApiResponse selectCountGroupByDate(Shoucang req, @PathVariable("columnName") String columnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = shoucangService.selectCountGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取收藏表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByDate/{xColumnName}/{yColumnName}/{dateType}")
    public ApiResponse selectSumGroupByDate(Shoucang req, @PathVariable("xColumnName") String xColumnName, @PathVariable("yColumnName") String yColumnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = shoucangService.selectSumGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取收藏表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}")
    public ApiResponse selectCountGroupByFatherId(Shoucang req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = shoucangService.selectCountGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取收藏表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}/{columnName}")
    public ApiResponse selectSumGroupByFatherId(Shoucang req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = shoucangService.selectSumGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //收藏数据导出Excel接口
    @IgnoreAuth
    @RequestMapping("/exportExcel")
    public void exportExcel(HttpServletResponse response) throws IOException {
        List<Shoucang> shoucangList = shoucangService.findAll();

        String[] headerCellList = {"id", "时间","视频名称","用户"};
        //excel表头为上面定义的字段注释
        Workbook wb = ExcelUtil.createWorkbook("收藏表", headerCellList, shoucangList, Shoucang.class);
        //注释掉上面一行，解开下面这一行则表示excel表头为字段名称
//        Workbook wb=ExcelUtil.createWorkbook("收藏表",null,shoucangList,Shoucang.class);

        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=export.xlsx");

        // 输出Excel文件到响应流
        OutputStream outputStream = response.getOutputStream();
        wb.write(outputStream);
        outputStream.flush();
    }

    //上传excel文件批量导入收藏数据接口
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
                    List<Map> maps = ExcelUtil.analysisExcel(sheet, Shoucang.class);
                    for (Map map : maps) {
                        Shoucang shoucang = BeanUtil.toBean(map, Shoucang.class);
                        shoucang.setId(null);
                        shoucangService.saveOrUpdate(shoucang);
                    }
                }
            }
            return ApiResponse.success("批量导入已完成");
        } catch (IOException e) {
            e.printStackTrace();
            return ApiResponse.failed("批量导入出错，请检查excel文件格式是否正确！");
        }
    }



    //按条件查询收藏分页数据方法(模糊匹配查询)
    private PageData<Shoucang> getPageList(Shoucang req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Shoucang> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Shoucang> shoucangList = shoucangService.findPage(pageWrap);
        return shoucangList;
    }

    //按条件查询收藏分页数据方法(完全匹配查询)
    private PageData<Shoucang> getPageListByEqualTo(Shoucang req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Shoucang> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Shoucang> shoucangList = shoucangService.findPageByEqualTo(pageWrap);
        return shoucangList;
    }

    //获取收藏查询数据搜索条件
    private PageWrap<Shoucang> getPageWrap(Shoucang req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Shoucang> pageWrap = new PageWrap<>();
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

    private void setTongjiWhereParams(Shoucang instance, Map<String, Object> params) {
        if (null != instance) {
        //时间shijian
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            params.put("shijian", instance.getShijian());
        }
        //视频名称shipinid
        if (null != instance.getShipinid()) {
            params.put("shipinid", instance.getShipinid());
        }
        //用户usersid
        if (null != instance.getUsersid()) {
            params.put("usersid", instance.getUsersid());
        }

        }
    }

}
