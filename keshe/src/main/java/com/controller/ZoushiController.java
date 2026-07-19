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
 * @ClassName ZoushiController
 * @Description 走失记录模块控制层
 */
@RequestMapping("zoushi")
@RestController
public class ZoushiController {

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




    //前台-根据条件获取走失记录列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqian")
    public ApiResponse<Zoushi> manaQian(Zoushi req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Zoushi> zoushiList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(zoushiList);
    }

    //前台-根据条件获取我的走失记录列表分页数据接口
    @RequestMapping("/manamyqian")
    public ApiResponse<Zoushi> manaMyQian(Zoushi req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Zoushi> zoushiList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(zoushiList);
    }

    //前台-根据条件获取走失记录图片列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqiantp")
    public ApiResponse<Zoushi> manaQianTp(Zoushi req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Zoushi> zoushiList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(zoushiList);
    }

    //前台-走失记录详情
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public ApiResponse<Zoushi> detail(@PathVariable("id") Integer id) {
        Zoushi info = zoushiService.findById(id);

        return ApiResponse.success(info);
    }

    //前台-走失记录添加接口
    @IgnoreAuth
    @PostMapping("/add")
    public ApiResponse<Integer> add(@RequestBody Zoushi req) {
        int result = zoushiService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-根据条件获取走失记录管理列表分页数据接口
    @RequestMapping("/mana")
    public ApiResponse<Zoushi> mana(Zoushi req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Zoushi> zoushiList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(zoushiList);
    }

    //后台-根据条件获取走失记录管理我的列表分页数据接口
    @RequestMapping("/manamy")
    public ApiResponse<Zoushi> manaMy(Zoushi req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Zoushi> zoushiList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(zoushiList);
    }

    //后台-根据条件获取走失记录查看列表分页数据接口
    @RequestMapping("/chakan")
    public ApiResponse<Zoushi> chakan(Zoushi req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Zoushi> zoushiList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(zoushiList);
    }

    //后台-根据条件获取走失记录查看我的列表分页数据接口
    @RequestMapping("/chakanmy")
    public ApiResponse<Zoushi> chakanMy(Zoushi req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Zoushi> zoushiList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(zoushiList);
    }



    //后台-走失记录详情
    @RequestMapping("/info/{id}")
    public ApiResponse<Zoushi> info(@PathVariable("id") Integer id) {
        Zoushi info = zoushiService.findById(id);
        return ApiResponse.success(info);
    }

    //后台-走失记录添加接口
    @PostMapping("/save")
    public ApiResponse<Integer> save(@RequestBody Zoushi req) {
        int result = zoushiService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-走失记录更新接口
    @PostMapping("/update")
    public ApiResponse<Integer> update(@RequestBody Zoushi req) {
        int result = zoushiService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //走失记录删除(含批量删除)接口
    @IgnoreAuth
    @RequestMapping("/delete")
    public ApiResponse<Integer> delete(@RequestBody Integer[] ids) {
        int result = 0;
        for (Integer id : ids) {
            result = zoushiService.deleteById(id);
        }
        return ApiResponse.success(result);
    }

    //走失记录单条删除接口
    @IgnoreAuth
    @RequestMapping("/deletebyid/{id}")
    public ApiResponse<Integer> deleteById(@PathVariable("id") Integer id) {
        int result = zoushiService.deleteById(id);
        return ApiResponse.success(result);
    }

    //走失记录修改接口
    @PostMapping("/set")
    public ApiResponse<Integer> set(@RequestBody Zoushi req) {
        int result = zoushiService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //走失记录审核接口
    @PostMapping("/shenhe")
    @ResponseBody
    public ApiResponse<Integer> shenhe(@RequestBody Zoushi req){
        int result = zoushiService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //走失记录审批接口
    @PostMapping("/shenpi")
    @ResponseBody
    public ApiResponse<Integer> shenpi(@RequestBody Zoushi req){
        int result = zoushiService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //走失记录状态修改接口
    @PostMapping("/setzhuangtai")
    @ResponseBody
    public ApiResponse<Integer> setZhuangtai(@RequestBody Zoushi req){
        int result = zoushiService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //走失记录支付接口
    @PostMapping("/zhifu")
    @ResponseBody
    public ApiResponse<Integer> zhifu(@RequestBody Zoushi req){
        int result = zoushiService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //获取所有走失记录数据接口
    @IgnoreAuth
    @RequestMapping("/all")
    public ApiResponse<Zoushi> zoushiAll(@RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Zoushi> zoushiList = zoushiService.findAll(sortProperty, orderType);
        return ApiResponse.success(zoushiList);
    }

    //根据条件（字符类型模糊匹配查询）获取走失记录数据接口
    @IgnoreAuth
    @RequestMapping("/search")
    public ApiResponse<Zoushi> zoushiSearch(Zoushi req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Zoushi> zoushiList = zoushiService.find(req, sortProperty, orderType);
        return ApiResponse.success(zoushiList);
    }

    //根据条件（字符类型完全匹配查询）获取走失记录数据接口
    @IgnoreAuth
    @RequestMapping("/searchByEqualTo")
    public ApiResponse<Zoushi> zoushiSearchByEqualTo(Zoushi req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Zoushi> zoushiList = zoushiService.findByEqualTo(req, sortProperty, orderType);
        return ApiResponse.success(zoushiList);
    }

    //根据条件获取走失记录表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCount")
    public ApiResponse selectCount(Zoushi req){
        Map<String, Object> params = new HashMap<>();
        setTongjiWhereParams(req, params);
        Integer result = zoushiService.selectCount(params);
        return ApiResponse.success(result);
    }

    //根据条件获取走失记录表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSum/{columnName}")
    public ApiResponse selectSum(Zoushi req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        Integer result = zoushiService.selectSum(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取走失记录表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroup/{columnName}")
    public ApiResponse selectCountGroup(Zoushi req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = zoushiService.selectCountGroup(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取走失记录表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroup/{xColumnName}/{yColumnName}")
    public ApiResponse selectSumGroup(Zoushi req, @PathVariable("xColumnName") String xColumnName,@PathVariable("yColumnName") String yColumnName){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = zoushiService.selectSumGroup(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取走失记录表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByDate/{columnName}/{dateType}")
    public ApiResponse selectCountGroupByDate(Zoushi req, @PathVariable("columnName") String columnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = zoushiService.selectCountGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取走失记录表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByDate/{xColumnName}/{yColumnName}/{dateType}")
    public ApiResponse selectSumGroupByDate(Zoushi req, @PathVariable("xColumnName") String xColumnName, @PathVariable("yColumnName") String yColumnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = zoushiService.selectSumGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取走失记录表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}")
    public ApiResponse selectCountGroupByFatherId(Zoushi req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = zoushiService.selectCountGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取走失记录表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}/{columnName}")
    public ApiResponse selectSumGroupByFatherId(Zoushi req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = zoushiService.selectSumGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //走失记录数据导出Excel接口
    @IgnoreAuth
    @RequestMapping("/exportExcel")
    public void exportExcel(HttpServletResponse response) throws IOException {
        List<Zoushi> zoushiList = zoushiService.findAll();

        String[] headerCellList = {"id", "姓名","性别","年龄","身高","体重","照片","描述","联系电话","发布日期","用户"};
        //excel表头为上面定义的字段注释
        Workbook wb = ExcelUtil.createWorkbook("走失记录表", headerCellList, zoushiList, Zoushi.class);
        //注释掉上面一行，解开下面这一行则表示excel表头为字段名称
//        Workbook wb=ExcelUtil.createWorkbook("走失记录表",null,zoushiList,Zoushi.class);

        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=export.xlsx");

        // 输出Excel文件到响应流
        OutputStream outputStream = response.getOutputStream();
        wb.write(outputStream);
        outputStream.flush();
    }

    //上传excel文件批量导入走失记录数据接口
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
                    List<Map> maps = ExcelUtil.analysisExcel(sheet, Zoushi.class);
                    for (Map map : maps) {
                        Zoushi zoushi = BeanUtil.toBean(map, Zoushi.class);
                        zoushi.setId(null);
                        zoushiService.saveOrUpdate(zoushi);
                    }
                }
            }
            return ApiResponse.success("批量导入已完成");
        } catch (IOException e) {
            e.printStackTrace();
            return ApiResponse.failed("批量导入出错，请检查excel文件格式是否正确！");
        }
    }



    //按条件查询走失记录分页数据方法(模糊匹配查询)
    private PageData<Zoushi> getPageList(Zoushi req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Zoushi> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Zoushi> zoushiList = zoushiService.findPage(pageWrap);
        return zoushiList;
    }

    //按条件查询走失记录分页数据方法(完全匹配查询)
    private PageData<Zoushi> getPageListByEqualTo(Zoushi req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Zoushi> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Zoushi> zoushiList = zoushiService.findPageByEqualTo(pageWrap);
        return zoushiList;
    }

    //获取走失记录查询数据搜索条件
    private PageWrap<Zoushi> getPageWrap(Zoushi req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Zoushi> pageWrap = new PageWrap<>();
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

    private void setTongjiWhereParams(Zoushi instance, Map<String, Object> params) {
        if (null != instance) {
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
            //身高shengao
            if (null != instance.getShengao() && !instance.getShengao().equals("")) {
                params.put("shengao", instance.getShengao());
            }
            //体重tizhong
            if (null != instance.getTizhong() && !instance.getTizhong().equals("")) {
                params.put("tizhong", instance.getTizhong());
            }
            //照片image
            if (null != instance.getImage() && !instance.getImage().equals("")) {
                params.put("image", instance.getImage());
            }
            //描述neirong
            if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
                params.put("neirong", instance.getNeirong());
            }
            //联系电话dianhua
            if (null != instance.getDianhua() && !instance.getDianhua().equals("")) {
                params.put("dianhua", instance.getDianhua());
            }
            //发布日期riqi
            if (null != instance.getRiqi() && !instance.getRiqi().equals("")) {
                params.put("riqi", instance.getRiqi());
            }
            //用户usersid
            if (null != instance.getUsersid()) {
                params.put("usersid", instance.getUsersid());
            }

        }
    }

}
