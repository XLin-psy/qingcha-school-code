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
 * @ClassName LiuyanController
 * @Description 留言模块控制层
 */
@RequestMapping("liuyan")
@RestController
public class LiuyanController {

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




    //前台-根据条件获取留言列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqian")
    public ApiResponse<Liuyan> manaQian(Liuyan req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Liuyan> liuyanList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(liuyanList);
    }

    //前台-根据条件获取我的留言列表分页数据接口
    @RequestMapping("/manamyqian")
    public ApiResponse<Liuyan> manaMyQian(Liuyan req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Liuyan> liuyanList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(liuyanList);
    }

    //前台-根据条件获取留言图片列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqiantp")
    public ApiResponse<Liuyan> manaQianTp(Liuyan req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Liuyan> liuyanList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(liuyanList);
    }

    //前台-留言详情
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public ApiResponse<Liuyan> detail(@PathVariable("id") Integer id) {
        Liuyan info = liuyanService.findById(id);

        return ApiResponse.success(info);
    }

    //前台-留言添加接口
    @IgnoreAuth
    @PostMapping("/add")
    public ApiResponse<Integer> add(@RequestBody Liuyan req) {
        int result = liuyanService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-根据条件获取留言管理列表分页数据接口
    @RequestMapping("/mana")
    public ApiResponse<Liuyan> mana(Liuyan req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Liuyan> liuyanList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(liuyanList);
    }

    //后台-根据条件获取留言管理我的列表分页数据接口
    @RequestMapping("/manamy")
    public ApiResponse<Liuyan> manaMy(Liuyan req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Liuyan> liuyanList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(liuyanList);
    }

    //后台-根据条件获取留言查看列表分页数据接口
    @RequestMapping("/chakan")
    public ApiResponse<Liuyan> chakan(Liuyan req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Liuyan> liuyanList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(liuyanList);
    }

    //后台-根据条件获取留言查看我的列表分页数据接口
    @RequestMapping("/chakanmy")
    public ApiResponse<Liuyan> chakanMy(Liuyan req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Liuyan> liuyanList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(liuyanList);
    }



    //后台-留言详情
    @RequestMapping("/info/{id}")
    public ApiResponse<Liuyan> info(@PathVariable("id") Integer id) {
        Liuyan info = liuyanService.findById(id);
        return ApiResponse.success(info);
    }

    //后台-留言添加接口
    @PostMapping("/save")
    public ApiResponse<Integer> save(@RequestBody Liuyan req) {
        int result = liuyanService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-留言更新接口
    @PostMapping("/update")
    public ApiResponse<Integer> update(@RequestBody Liuyan req) {
        int result = liuyanService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //留言删除(含批量删除)接口
    @IgnoreAuth
    @RequestMapping("/delete")
    public ApiResponse<Integer> delete(@RequestBody Integer[] ids) {
        int result = 0;
        for (Integer id : ids) {
            result = liuyanService.deleteById(id);
        }
        return ApiResponse.success(result);
    }

    //留言单条删除接口
    @IgnoreAuth
    @RequestMapping("/deletebyid/{id}")
    public ApiResponse<Integer> deleteById(@PathVariable("id") Integer id) {
        int result = liuyanService.deleteById(id);
        return ApiResponse.success(result);
    }

    //留言修改接口
    @PostMapping("/set")
    public ApiResponse<Integer> set(@RequestBody Liuyan req) {
        int result = liuyanService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //留言审核接口
    @PostMapping("/shenhe")
    @ResponseBody
    public ApiResponse<Integer> shenhe(@RequestBody Liuyan req){
        int result = liuyanService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //留言审批接口
    @PostMapping("/shenpi")
    @ResponseBody
    public ApiResponse<Integer> shenpi(@RequestBody Liuyan req){
        int result = liuyanService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //留言状态修改接口
    @PostMapping("/setzhuangtai")
    @ResponseBody
    public ApiResponse<Integer> setZhuangtai(@RequestBody Liuyan req){
        int result = liuyanService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //留言支付接口
    @PostMapping("/zhifu")
    @ResponseBody
    public ApiResponse<Integer> zhifu(@RequestBody Liuyan req){
        int result = liuyanService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //获取所有留言数据接口
    @IgnoreAuth
    @RequestMapping("/all")
    public ApiResponse<Liuyan> liuyanAll(@RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Liuyan> liuyanList = liuyanService.findAll(sortProperty, orderType);
        return ApiResponse.success(liuyanList);
    }

    //根据条件（字符类型模糊匹配查询）获取留言数据接口
    @IgnoreAuth
    @RequestMapping("/search")
    public ApiResponse<Liuyan> liuyanSearch(Liuyan req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Liuyan> liuyanList = liuyanService.find(req, sortProperty, orderType);
        return ApiResponse.success(liuyanList);
    }

    //根据条件（字符类型完全匹配查询）获取留言数据接口
    @IgnoreAuth
    @RequestMapping("/searchByEqualTo")
    public ApiResponse<Liuyan> liuyanSearchByEqualTo(Liuyan req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Liuyan> liuyanList = liuyanService.findByEqualTo(req, sortProperty, orderType);
        return ApiResponse.success(liuyanList);
    }

    //根据条件获取留言表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCount")
    public ApiResponse selectCount(Liuyan req){
        Map<String, Object> params = new HashMap<>();
        setTongjiWhereParams(req, params);
        Integer result = liuyanService.selectCount(params);
        return ApiResponse.success(result);
    }

    //根据条件获取留言表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSum/{columnName}")
    public ApiResponse selectSum(Liuyan req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        Integer result = liuyanService.selectSum(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取留言表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroup/{columnName}")
    public ApiResponse selectCountGroup(Liuyan req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = liuyanService.selectCountGroup(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取留言表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroup/{xColumnName}/{yColumnName}")
    public ApiResponse selectSumGroup(Liuyan req, @PathVariable("xColumnName") String xColumnName,@PathVariable("yColumnName") String yColumnName){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = liuyanService.selectSumGroup(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取留言表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByDate/{columnName}/{dateType}")
    public ApiResponse selectCountGroupByDate(Liuyan req, @PathVariable("columnName") String columnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = liuyanService.selectCountGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取留言表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByDate/{xColumnName}/{yColumnName}/{dateType}")
    public ApiResponse selectSumGroupByDate(Liuyan req, @PathVariable("xColumnName") String xColumnName, @PathVariable("yColumnName") String yColumnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = liuyanService.selectSumGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取留言表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}")
    public ApiResponse selectCountGroupByFatherId(Liuyan req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = liuyanService.selectCountGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取留言表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}/{columnName}")
    public ApiResponse selectSumGroupByFatherId(Liuyan req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = liuyanService.selectSumGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //留言数据导出Excel接口
    @IgnoreAuth
    @RequestMapping("/exportExcel")
    public void exportExcel(HttpServletResponse response) throws IOException {
        List<Liuyan> liuyanList = liuyanService.findAll();

        String[] headerCellList = {"id", "标题","内容","时间","用户","回复"};
        //excel表头为上面定义的字段注释
        Workbook wb = ExcelUtil.createWorkbook("留言表", headerCellList, liuyanList, Liuyan.class);
        //注释掉上面一行，解开下面这一行则表示excel表头为字段名称
//        Workbook wb=ExcelUtil.createWorkbook("留言表",null,liuyanList,Liuyan.class);

        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=export.xlsx");

        // 输出Excel文件到响应流
        OutputStream outputStream = response.getOutputStream();
        wb.write(outputStream);
        outputStream.flush();
    }

    //上传excel文件批量导入留言数据接口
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
                    List<Map> maps = ExcelUtil.analysisExcel(sheet, Liuyan.class);
                    for (Map map : maps) {
                        Liuyan liuyan = BeanUtil.toBean(map, Liuyan.class);
                        liuyan.setId(null);
                        liuyanService.saveOrUpdate(liuyan);
                    }
                }
            }
            return ApiResponse.success("批量导入已完成");
        } catch (IOException e) {
            e.printStackTrace();
            return ApiResponse.failed("批量导入出错，请检查excel文件格式是否正确！");
        }
    }



    //按条件查询留言分页数据方法(模糊匹配查询)
    private PageData<Liuyan> getPageList(Liuyan req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Liuyan> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Liuyan> liuyanList = liuyanService.findPage(pageWrap);
        return liuyanList;
    }

    //按条件查询留言分页数据方法(完全匹配查询)
    private PageData<Liuyan> getPageListByEqualTo(Liuyan req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Liuyan> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Liuyan> liuyanList = liuyanService.findPageByEqualTo(pageWrap);
        return liuyanList;
    }

    //获取留言查询数据搜索条件
    private PageWrap<Liuyan> getPageWrap(Liuyan req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Liuyan> pageWrap = new PageWrap<>();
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

    private void setTongjiWhereParams(Liuyan instance, Map<String, Object> params) {
        if (null != instance) {
        //标题biaoti
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            params.put("biaoti", instance.getBiaoti());
        }
        //内容neirong
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            params.put("neirong", instance.getNeirong());
        }
        //时间liuyanshijian
        if (null != instance.getLiuyanshijian() && !instance.getLiuyanshijian().equals("")) {
            params.put("liuyanshijian", instance.getLiuyanshijian());
        }
        //用户usersid
        if (null != instance.getUsersid()) {
            params.put("usersid", instance.getUsersid());
        }
        //回复huifu
        if (null != instance.getHuifu() && !instance.getHuifu().equals("")) {
            params.put("huifu", instance.getHuifu());
        }

        }
    }

}
