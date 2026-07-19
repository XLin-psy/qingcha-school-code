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
 * @ClassName ChengzhangController
 * @Description 成长记录模块控制层
 */
@RequestMapping("chengzhang")
@RestController
public class ChengzhangController {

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




    //前台-根据条件获取成长记录列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqian")
    public ApiResponse<Chengzhang> manaQian(Chengzhang req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Chengzhang> chengzhangList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(chengzhangList);
    }

    //前台-根据条件获取我的成长记录列表分页数据接口
    @RequestMapping("/manamyqian")
    public ApiResponse<Chengzhang> manaMyQian(Chengzhang req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Chengzhang> chengzhangList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(chengzhangList);
    }

    //前台-根据条件获取成长记录图片列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqiantp")
    public ApiResponse<Chengzhang> manaQianTp(Chengzhang req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Chengzhang> chengzhangList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(chengzhangList);
    }

    //前台-成长记录详情
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public ApiResponse<Chengzhang> detail(@PathVariable("id") Integer id) {
        Chengzhang info = chengzhangService.findById(id);

        return ApiResponse.success(info);
    }

    //前台-成长记录添加接口
    @IgnoreAuth
    @PostMapping("/add")
    public ApiResponse<Integer> add(@RequestBody Chengzhang req) {
        int result = chengzhangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-根据条件获取成长记录管理列表分页数据接口
    @RequestMapping("/mana")
    public ApiResponse<Chengzhang> mana(Chengzhang req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Chengzhang> chengzhangList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(chengzhangList);
    }

    //后台-根据条件获取成长记录管理我的列表分页数据接口
    @RequestMapping("/manamy")
    public ApiResponse<Chengzhang> manaMy(Chengzhang req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Chengzhang> chengzhangList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(chengzhangList);
    }

    //后台-根据条件获取成长记录查看列表分页数据接口
    @RequestMapping("/chakan")
    public ApiResponse<Chengzhang> chakan(Chengzhang req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Chengzhang> chengzhangList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(chengzhangList);
    }

    //后台-根据条件获取成长记录查看我的列表分页数据接口
    @RequestMapping("/chakanmy")
    public ApiResponse<Chengzhang> chakanMy(Chengzhang req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Chengzhang> chengzhangList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(chengzhangList);
    }



    //后台-成长记录详情
    @RequestMapping("/info/{id}")
    public ApiResponse<Chengzhang> info(@PathVariable("id") Integer id) {
        Chengzhang info = chengzhangService.findById(id);
        return ApiResponse.success(info);
    }

    //后台-成长记录添加接口
    @PostMapping("/save")
    public ApiResponse<Integer> save(@RequestBody Chengzhang req) {
        int result = chengzhangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-成长记录更新接口
    @PostMapping("/update")
    public ApiResponse<Integer> update(@RequestBody Chengzhang req) {
        int result = chengzhangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //成长记录删除(含批量删除)接口
    @IgnoreAuth
    @RequestMapping("/delete")
    public ApiResponse<Integer> delete(@RequestBody Integer[] ids) {
        int result = 0;
        for (Integer id : ids) {
            result = chengzhangService.deleteById(id);
        }
        return ApiResponse.success(result);
    }

    //成长记录单条删除接口
    @IgnoreAuth
    @RequestMapping("/deletebyid/{id}")
    public ApiResponse<Integer> deleteById(@PathVariable("id") Integer id) {
        int result = chengzhangService.deleteById(id);
        return ApiResponse.success(result);
    }

    //成长记录修改接口
    @PostMapping("/set")
    public ApiResponse<Integer> set(@RequestBody Chengzhang req) {
        int result = chengzhangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //成长记录审核接口
    @PostMapping("/shenhe")
    @ResponseBody
    public ApiResponse<Integer> shenhe(@RequestBody Chengzhang req){
        int result = chengzhangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //成长记录审批接口
    @PostMapping("/shenpi")
    @ResponseBody
    public ApiResponse<Integer> shenpi(@RequestBody Chengzhang req){
        int result = chengzhangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //成长记录状态修改接口
    @PostMapping("/setzhuangtai")
    @ResponseBody
    public ApiResponse<Integer> setZhuangtai(@RequestBody Chengzhang req){
        int result = chengzhangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //成长记录支付接口
    @PostMapping("/zhifu")
    @ResponseBody
    public ApiResponse<Integer> zhifu(@RequestBody Chengzhang req){
        int result = chengzhangService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //获取所有成长记录数据接口
    @IgnoreAuth
    @RequestMapping("/all")
    public ApiResponse<Chengzhang> chengzhangAll(@RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Chengzhang> chengzhangList = chengzhangService.findAll(sortProperty, orderType);
        return ApiResponse.success(chengzhangList);
    }

    //根据条件（字符类型模糊匹配查询）获取成长记录数据接口
    @IgnoreAuth
    @RequestMapping("/search")
    public ApiResponse<Chengzhang> chengzhangSearch(Chengzhang req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Chengzhang> chengzhangList = chengzhangService.find(req, sortProperty, orderType);
        return ApiResponse.success(chengzhangList);
    }

    //根据条件（字符类型完全匹配查询）获取成长记录数据接口
    @IgnoreAuth
    @RequestMapping("/searchByEqualTo")
    public ApiResponse<Chengzhang> chengzhangSearchByEqualTo(Chengzhang req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Chengzhang> chengzhangList = chengzhangService.findByEqualTo(req, sortProperty, orderType);
        return ApiResponse.success(chengzhangList);
    }

    //根据条件获取成长记录表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCount")
    public ApiResponse selectCount(Chengzhang req){
        Map<String, Object> params = new HashMap<>();
        setTongjiWhereParams(req, params);
        Integer result = chengzhangService.selectCount(params);
        return ApiResponse.success(result);
    }

    //根据条件获取成长记录表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSum/{columnName}")
    public ApiResponse selectSum(Chengzhang req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        Integer result = chengzhangService.selectSum(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取成长记录表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroup/{columnName}")
    public ApiResponse selectCountGroup(Chengzhang req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = chengzhangService.selectCountGroup(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取成长记录表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroup/{xColumnName}/{yColumnName}")
    public ApiResponse selectSumGroup(Chengzhang req, @PathVariable("xColumnName") String xColumnName,@PathVariable("yColumnName") String yColumnName){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = chengzhangService.selectSumGroup(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取成长记录表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByDate/{columnName}/{dateType}")
    public ApiResponse selectCountGroupByDate(Chengzhang req, @PathVariable("columnName") String columnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = chengzhangService.selectCountGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取成长记录表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByDate/{xColumnName}/{yColumnName}/{dateType}")
    public ApiResponse selectSumGroupByDate(Chengzhang req, @PathVariable("xColumnName") String xColumnName, @PathVariable("yColumnName") String yColumnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = chengzhangService.selectSumGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取成长记录表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}")
    public ApiResponse selectCountGroupByFatherId(Chengzhang req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = chengzhangService.selectCountGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取成长记录表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}/{columnName}")
    public ApiResponse selectSumGroupByFatherId(Chengzhang req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = chengzhangService.selectSumGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //成长记录数据导出Excel接口
    @IgnoreAuth
    @RequestMapping("/exportExcel")
    public void exportExcel(HttpServletResponse response) throws IOException {
        List<Chengzhang> chengzhangList = chengzhangService.findAll();

        String[] headerCellList = {"id", "姓名","身高","体重","医疗记录","添加日期","家长"};
        //excel表头为上面定义的字段注释
        Workbook wb = ExcelUtil.createWorkbook("成长记录表", headerCellList, chengzhangList, Chengzhang.class);
        //注释掉上面一行，解开下面这一行则表示excel表头为字段名称
//        Workbook wb=ExcelUtil.createWorkbook("成长记录表",null,chengzhangList,Chengzhang.class);

        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=export.xlsx");

        // 输出Excel文件到响应流
        OutputStream outputStream = response.getOutputStream();
        wb.write(outputStream);
        outputStream.flush();
    }

    //上传excel文件批量导入成长记录数据接口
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
                    List<Map> maps = ExcelUtil.analysisExcel(sheet, Chengzhang.class);
                    for (Map map : maps) {
                        Chengzhang chengzhang = BeanUtil.toBean(map, Chengzhang.class);
                        chengzhang.setId(null);
                        chengzhangService.saveOrUpdate(chengzhang);
                    }
                }
            }
            return ApiResponse.success("批量导入已完成");
        } catch (IOException e) {
            e.printStackTrace();
            return ApiResponse.failed("批量导入出错，请检查excel文件格式是否正确！");
        }
    }


    //后台-通过婴儿信息管理我的成长记录列表页面
    @RequestMapping("/manamybyyingerusersid")
    public ApiResponse<Chengzhang> manaMyByyingerUsersid(Chengzhang req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        Users users = (Users)request.getSession().getAttribute("users");
        List<Integer> yingerids = new ArrayList<>();
        PageData<Chengzhang> chengzhangList = PageData.from(new PageInfo<>());
        if (null != users) {
            Yinger yinger = new Yinger();
            yinger.setUsersid(users.getId());
            List<Yinger> yingers = yingerService.find(yinger);

            if (null != yingers && yingers.size() > 0) {
                for (Yinger info : yingers) {
                    yingerids.add(info.getId());
                }
            }
        }
        if (yingerids.size() > 0){
            PageWrap<Chengzhang> pageWrap = new PageWrap<Chengzhang>();
            pageWrap.setModel(req);
            pageWrap.setPageNum(pageNo);
            pageWrap.setPageSize(pageSize);
            PageWrap.SortData sortData = new PageWrap.SortData();
            sortData.setDirection(orderType);
            sortData.setProperty(sortProperty);
            List<PageWrap.SortData> sorts = new ArrayList<>();
            sorts.add(sortData);
            pageWrap.setSorts(sorts);
            chengzhangList = chengzhangService.findPageByyingerIds(pageWrap,yingerids);
        }
        return ApiResponse.success(chengzhangList);
    }


    //按条件查询成长记录分页数据方法(模糊匹配查询)
    private PageData<Chengzhang> getPageList(Chengzhang req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Chengzhang> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Chengzhang> chengzhangList = chengzhangService.findPage(pageWrap);
        return chengzhangList;
    }

    //按条件查询成长记录分页数据方法(完全匹配查询)
    private PageData<Chengzhang> getPageListByEqualTo(Chengzhang req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Chengzhang> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Chengzhang> chengzhangList = chengzhangService.findPageByEqualTo(pageWrap);
        return chengzhangList;
    }

    //获取成长记录查询数据搜索条件
    private PageWrap<Chengzhang> getPageWrap(Chengzhang req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Chengzhang> pageWrap = new PageWrap<>();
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

    private void setTongjiWhereParams(Chengzhang instance, Map<String, Object> params) {
        if (null != instance) {
        //姓名yingerid
        if (null != instance.getYingerid()) {
            params.put("yingerid", instance.getYingerid());
        }
        //身高shengao
        if (null != instance.getShengao() && !instance.getShengao().equals("")) {
            params.put("shengao", instance.getShengao());
        }
        //体重tizhong
        if (null != instance.getTizhong() && !instance.getTizhong().equals("")) {
            params.put("tizhong", instance.getTizhong());
        }
        //医疗记录neirong
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            params.put("neirong", instance.getNeirong());
        }
        //添加日期riqi
        if (null != instance.getRiqi() && !instance.getRiqi().equals("")) {
            params.put("riqi", instance.getRiqi());
        }
        //家长usersid
        if (null != instance.getUsersid()) {
            params.put("usersid", instance.getUsersid());
        }

        }
    }

}
