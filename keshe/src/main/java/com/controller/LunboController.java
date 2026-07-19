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
 * @ClassName LunboController
 * @Description 轮播图模块控制层
 */
@RequestMapping("lunbo")
@RestController
public class LunboController {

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




    //前台-根据条件获取轮播图列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqian")
    public ApiResponse<Lunbo> manaQian(Lunbo req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Lunbo> lunboList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(lunboList);
    }

    //前台-根据条件获取我的轮播图列表分页数据接口
    @RequestMapping("/manamyqian")
    public ApiResponse<Lunbo> manaMyQian(Lunbo req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Lunbo> lunboList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(lunboList);
    }

    //前台-根据条件获取轮播图图片列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqiantp")
    public ApiResponse<Lunbo> manaQianTp(Lunbo req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Lunbo> lunboList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(lunboList);
    }

    //前台-轮播图详情
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public ApiResponse<Lunbo> detail(@PathVariable("id") Integer id) {
        Lunbo info = lunboService.findById(id);

        return ApiResponse.success(info);
    }

    //前台-轮播图添加接口
    @IgnoreAuth
    @PostMapping("/add")
    public ApiResponse<Integer> add(@RequestBody Lunbo req) {
        int result = lunboService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-根据条件获取轮播图管理列表分页数据接口
    @RequestMapping("/mana")
    public ApiResponse<Lunbo> mana(Lunbo req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Lunbo> lunboList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(lunboList);
    }

    //后台-根据条件获取轮播图管理我的列表分页数据接口
    @RequestMapping("/manamy")
    public ApiResponse<Lunbo> manaMy(Lunbo req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Lunbo> lunboList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(lunboList);
    }

    //后台-根据条件获取轮播图查看列表分页数据接口
    @RequestMapping("/chakan")
    public ApiResponse<Lunbo> chakan(Lunbo req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Lunbo> lunboList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(lunboList);
    }

    //后台-根据条件获取轮播图查看我的列表分页数据接口
    @RequestMapping("/chakanmy")
    public ApiResponse<Lunbo> chakanMy(Lunbo req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Lunbo> lunboList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(lunboList);
    }



    //后台-轮播图详情
    @RequestMapping("/info/{id}")
    public ApiResponse<Lunbo> info(@PathVariable("id") Integer id) {
        Lunbo info = lunboService.findById(id);
        return ApiResponse.success(info);
    }

    //后台-轮播图添加接口
    @PostMapping("/save")
    public ApiResponse<Integer> save(@RequestBody Lunbo req) {
        int result = lunboService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-轮播图更新接口
    @PostMapping("/update")
    public ApiResponse<Integer> update(@RequestBody Lunbo req) {
        int result = lunboService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //轮播图删除(含批量删除)接口
    @IgnoreAuth
    @RequestMapping("/delete")
    public ApiResponse<Integer> delete(@RequestBody Integer[] ids) {
        int result = 0;
        for (Integer id : ids) {
            result = lunboService.deleteById(id);
        }
        return ApiResponse.success(result);
    }

    //轮播图单条删除接口
    @IgnoreAuth
    @RequestMapping("/deletebyid/{id}")
    public ApiResponse<Integer> deleteById(@PathVariable("id") Integer id) {
        int result = lunboService.deleteById(id);
        return ApiResponse.success(result);
    }

    //轮播图修改接口
    @PostMapping("/set")
    public ApiResponse<Integer> set(@RequestBody Lunbo req) {
        int result = lunboService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //轮播图审核接口
    @PostMapping("/shenhe")
    @ResponseBody
    public ApiResponse<Integer> shenhe(@RequestBody Lunbo req){
        int result = lunboService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //轮播图审批接口
    @PostMapping("/shenpi")
    @ResponseBody
    public ApiResponse<Integer> shenpi(@RequestBody Lunbo req){
        int result = lunboService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //轮播图状态修改接口
    @PostMapping("/setzhuangtai")
    @ResponseBody
    public ApiResponse<Integer> setZhuangtai(@RequestBody Lunbo req){
        int result = lunboService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //轮播图支付接口
    @PostMapping("/zhifu")
    @ResponseBody
    public ApiResponse<Integer> zhifu(@RequestBody Lunbo req){
        int result = lunboService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //获取所有轮播图数据接口
    @IgnoreAuth
    @RequestMapping("/all")
    public ApiResponse<Lunbo> lunboAll(@RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Lunbo> lunboList = lunboService.findAll(sortProperty, orderType);
        return ApiResponse.success(lunboList);
    }

    //根据条件（字符类型模糊匹配查询）获取轮播图数据接口
    @IgnoreAuth
    @RequestMapping("/search")
    public ApiResponse<Lunbo> lunboSearch(Lunbo req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Lunbo> lunboList = lunboService.find(req, sortProperty, orderType);
        return ApiResponse.success(lunboList);
    }

    //根据条件（字符类型完全匹配查询）获取轮播图数据接口
    @IgnoreAuth
    @RequestMapping("/searchByEqualTo")
    public ApiResponse<Lunbo> lunboSearchByEqualTo(Lunbo req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Lunbo> lunboList = lunboService.findByEqualTo(req, sortProperty, orderType);
        return ApiResponse.success(lunboList);
    }

    //根据条件获取轮播图表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCount")
    public ApiResponse selectCount(Lunbo req){
        Map<String, Object> params = new HashMap<>();
        setTongjiWhereParams(req, params);
        Integer result = lunboService.selectCount(params);
        return ApiResponse.success(result);
    }

    //根据条件获取轮播图表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSum/{columnName}")
    public ApiResponse selectSum(Lunbo req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        Integer result = lunboService.selectSum(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取轮播图表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroup/{columnName}")
    public ApiResponse selectCountGroup(Lunbo req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = lunboService.selectCountGroup(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取轮播图表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroup/{xColumnName}/{yColumnName}")
    public ApiResponse selectSumGroup(Lunbo req, @PathVariable("xColumnName") String xColumnName,@PathVariable("yColumnName") String yColumnName){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = lunboService.selectSumGroup(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取轮播图表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByDate/{columnName}/{dateType}")
    public ApiResponse selectCountGroupByDate(Lunbo req, @PathVariable("columnName") String columnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = lunboService.selectCountGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取轮播图表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByDate/{xColumnName}/{yColumnName}/{dateType}")
    public ApiResponse selectSumGroupByDate(Lunbo req, @PathVariable("xColumnName") String xColumnName, @PathVariable("yColumnName") String yColumnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = lunboService.selectSumGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取轮播图表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}")
    public ApiResponse selectCountGroupByFatherId(Lunbo req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = lunboService.selectCountGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取轮播图表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}/{columnName}")
    public ApiResponse selectSumGroupByFatherId(Lunbo req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = lunboService.selectSumGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //轮播图数据导出Excel接口
    @IgnoreAuth
    @RequestMapping("/exportExcel")
    public void exportExcel(HttpServletResponse response) throws IOException {
        List<Lunbo> lunboList = lunboService.findAll();

        String[] headerCellList = {"id", "标题","图片"};
        //excel表头为上面定义的字段注释
        Workbook wb = ExcelUtil.createWorkbook("轮播图表", headerCellList, lunboList, Lunbo.class);
        //注释掉上面一行，解开下面这一行则表示excel表头为字段名称
//        Workbook wb=ExcelUtil.createWorkbook("轮播图表",null,lunboList,Lunbo.class);

        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=export.xlsx");

        // 输出Excel文件到响应流
        OutputStream outputStream = response.getOutputStream();
        wb.write(outputStream);
        outputStream.flush();
    }

    //上传excel文件批量导入轮播图数据接口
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
                    List<Map> maps = ExcelUtil.analysisExcel(sheet, Lunbo.class);
                    for (Map map : maps) {
                        Lunbo lunbo = BeanUtil.toBean(map, Lunbo.class);
                        lunbo.setId(null);
                        lunboService.saveOrUpdate(lunbo);
                    }
                }
            }
            return ApiResponse.success("批量导入已完成");
        } catch (IOException e) {
            e.printStackTrace();
            return ApiResponse.failed("批量导入出错，请检查excel文件格式是否正确！");
        }
    }



    //按条件查询轮播图分页数据方法(模糊匹配查询)
    private PageData<Lunbo> getPageList(Lunbo req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Lunbo> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Lunbo> lunboList = lunboService.findPage(pageWrap);
        return lunboList;
    }

    //按条件查询轮播图分页数据方法(完全匹配查询)
    private PageData<Lunbo> getPageListByEqualTo(Lunbo req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Lunbo> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Lunbo> lunboList = lunboService.findPageByEqualTo(pageWrap);
        return lunboList;
    }

    //获取轮播图查询数据搜索条件
    private PageWrap<Lunbo> getPageWrap(Lunbo req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Lunbo> pageWrap = new PageWrap<>();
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

    private void setTongjiWhereParams(Lunbo instance, Map<String, Object> params) {
        if (null != instance) {
            //标题biaoti
            if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
                params.put("biaoti", instance.getBiaoti());
            }
            //图片image
            if (null != instance.getImage() && !instance.getImage().equals("")) {
                params.put("image", instance.getImage());
            }

        }
    }

}
