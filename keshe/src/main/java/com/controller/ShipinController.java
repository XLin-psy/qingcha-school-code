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
 * @ClassName ShipinController
 * @Description 早教课程模块控制层
 */
@RequestMapping("shipin")
@RestController
public class ShipinController {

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


    //前台-根据用户评论的早教课程类别推荐早教课程
    @IgnoreAuth
    @RequestMapping("/tuijianlistbypinglunusersidofleibie")
    public ApiResponse<Shipin> tuijianListByPinglunUsersidOfLeibie(@RequestParam(defaultValue = "10", value = "pageSize") int pageSize,  @RequestParam(defaultValue = "0", value = "usersId") Integer usersId) {
        List<Shipin> tuijianList = new ArrayList();
        if (null != usersId && usersId > 0) {
            //获取用户评论的早教课程
            Pinglun pinglun = new Pinglun();
            pinglun.setUsersid(usersId);
            List<Pinglun> pinglunList = pinglunService.find(pinglun);
            if (pinglunList.size() > 0) {
                List<Integer> idList = new ArrayList();
                for (Pinglun item : pinglunList) {
                    Shipin info = item.getShipin();
                    if (null != info) {
                        Integer id = info.getLeibieid();
                        //获取早教课程的每个类别并去重
                        if (null != id && !idList.contains(id)) {
                            idList.add(id);
                        }
                    }
                }

                //根据类别id随机获取对应类别的一个早教课程
                for (Integer id : idList) {
                    //推荐列表里的数量不用超过需要的数量
                    if (tuijianList.size() == pageSize) {
                        break;
                    }
                    Shipin info = new Shipin();
                    info.setLeibieid(id);
                    List<Shipin> list = shipinService.find(info);
                    if (list.size() > 0) {
                        //随机取一条数据
                        Random random = new Random();
                        tuijianList.add(list.get(random.nextInt(list.size())));
                    }
                }
            }
        }

        //数量不够再补充
        if (tuijianList.size() < pageSize) {
            List<Shipin> list = shipinService.findAll();
            for (Shipin info : list) {
                // 不用超过需要的数量
                if (tuijianList.size() == pageSize) {
                    break;
                }
                //保证推荐列表里的数据不重复
                if (!tuijianList.stream().anyMatch(u -> u.getId().equals(info.getId()))) {
                    tuijianList.add(info);
                }
            }
        }

        return ApiResponse.success(tuijianList);
    }
    //前台-根据用户收藏的早教课程类别推荐早教课程
    @IgnoreAuth
    @RequestMapping("/tuijianlistbyshoucangusersidofleibie")
    public ApiResponse<Shipin> tuijianListByShoucangUsersidOfLeibie(@RequestParam(defaultValue = "10", value = "pageSize") int pageSize,  @RequestParam(defaultValue = "0", value = "usersId") Integer usersId) {
        List<Shipin> tuijianList = new ArrayList();
        if (null != usersId && usersId > 0) {
            //获取用户收藏的早教课程
            Shoucang shoucang = new Shoucang();
            shoucang.setUsersid(usersId);
            List<Shoucang> shoucangList = shoucangService.find(shoucang);
            if (shoucangList.size() > 0) {
                List<Integer> idList = new ArrayList();
                for (Shoucang item : shoucangList) {
                    Shipin info = item.getShipin();
                    if (null != info) {
                        Integer id = info.getLeibieid();
                        //获取早教课程的每个类别并去重
                        if (null != id && !idList.contains(id)) {
                            idList.add(id);
                        }
                    }
                }

                //根据类别id随机获取对应类别的一个早教课程
                for (Integer id : idList) {
                    //推荐列表里的数量不用超过需要的数量
                    if (tuijianList.size() == pageSize) {
                        break;
                    }
                    Shipin info = new Shipin();
                    info.setLeibieid(id);
                    List<Shipin> list = shipinService.find(info);
                    if (list.size() > 0) {
                        //随机取一条数据
                        Random random = new Random();
                        tuijianList.add(list.get(random.nextInt(list.size())));
                    }
                }
            }
        }

        //数量不够再补充
        if (tuijianList.size() < pageSize) {
            List<Shipin> list = shipinService.findAll();
            for (Shipin info : list) {
                // 不用超过需要的数量
                if (tuijianList.size() == pageSize) {
                    break;
                }
                //保证推荐列表里的数据不重复
                if (!tuijianList.stream().anyMatch(u -> u.getId().equals(info.getId()))) {
                    tuijianList.add(info);
                }
            }
        }

        return ApiResponse.success(tuijianList);
    }


    //前台-根据条件获取早教课程列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqian")
    public ApiResponse<Shipin> manaQian(Shipin req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Shipin> shipinList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(shipinList);
    }

    //前台-根据条件获取我的早教课程列表分页数据接口
    @RequestMapping("/manamyqian")
    public ApiResponse<Shipin> manaMyQian(Shipin req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Shipin> shipinList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(shipinList);
    }

    //前台-根据条件获取早教课程图片列表分页数据接口
    @IgnoreAuth
    @RequestMapping("/manaqiantp")
    public ApiResponse<Shipin> manaQianTp(Shipin req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Shipin> shipinList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(shipinList);
    }

    //前台-早教课程详情
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public ApiResponse<Shipin> detail(@PathVariable("id") Integer id) {
        Shipin info = shipinService.findById(id);
        //前台详情页每次打开点击次数加上
        info.setDianjicishu(info.getDianjicishu() + 1);
        shipinService.saveOrUpdate(info);

        return ApiResponse.success(info);
    }

    //前台-早教课程添加接口
    @IgnoreAuth
    @PostMapping("/add")
    public ApiResponse<Integer> add(@RequestBody Shipin req) {
        int result = shipinService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-根据条件获取早教课程管理列表分页数据接口
    @RequestMapping("/mana")
    public ApiResponse<Shipin> mana(Shipin req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Shipin> shipinList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(shipinList);
    }

    //后台-根据条件获取早教课程管理我的列表分页数据接口
    @RequestMapping("/manamy")
    public ApiResponse<Shipin> manaMy(Shipin req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Shipin> shipinList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(shipinList);
    }

    //后台-根据条件获取早教课程查看列表分页数据接口
    @RequestMapping("/chakan")
    public ApiResponse<Shipin> chakan(Shipin req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Shipin> shipinList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(shipinList);
    }

    //后台-根据条件获取早教课程查看我的列表分页数据接口
    @RequestMapping("/chakanmy")
    public ApiResponse<Shipin> chakanMy(Shipin req, @RequestParam(defaultValue = "1", value = "pageNo") int pageNo, @RequestParam(defaultValue = "10", value = "pageSize") int pageSize, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        PageData<Shipin> shipinList = getPageList(req, pageNo, pageSize, sortProperty, orderType);
        return ApiResponse.success(shipinList);
    }



    //后台-早教课程详情
    @RequestMapping("/info/{id}")
    public ApiResponse<Shipin> info(@PathVariable("id") Integer id) {
        Shipin info = shipinService.findById(id);
        return ApiResponse.success(info);
    }

    //后台-早教课程添加接口
    @PostMapping("/save")
    public ApiResponse<Integer> save(@RequestBody Shipin req) {
        int result = shipinService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //后台-早教课程更新接口
    @PostMapping("/update")
    public ApiResponse<Integer> update(@RequestBody Shipin req) {
        int result = shipinService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //早教课程删除(含批量删除)接口
    @IgnoreAuth
    @RequestMapping("/delete")
    public ApiResponse<Integer> delete(@RequestBody Integer[] ids) {
        int result = 0;
        for (Integer id : ids) {
            result = shipinService.deleteById(id);
        }
        return ApiResponse.success(result);
    }

    //早教课程单条删除接口
    @IgnoreAuth
    @RequestMapping("/deletebyid/{id}")
    public ApiResponse<Integer> deleteById(@PathVariable("id") Integer id) {
        int result = shipinService.deleteById(id);
        return ApiResponse.success(result);
    }

    //早教课程修改接口
    @PostMapping("/set")
    public ApiResponse<Integer> set(@RequestBody Shipin req) {
        int result = shipinService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //早教课程审核接口
    @PostMapping("/shenhe")
    @ResponseBody
    public ApiResponse<Integer> shenhe(@RequestBody Shipin req){
        int result = shipinService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //早教课程审批接口
    @PostMapping("/shenpi")
    @ResponseBody
    public ApiResponse<Integer> shenpi(@RequestBody Shipin req){
        int result = shipinService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //早教课程状态修改接口
    @PostMapping("/setzhuangtai")
    @ResponseBody
    public ApiResponse<Integer> setZhuangtai(@RequestBody Shipin req){
        int result = shipinService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //早教课程支付接口
    @PostMapping("/zhifu")
    @ResponseBody
    public ApiResponse<Integer> zhifu(@RequestBody Shipin req){
        int result = shipinService.saveOrUpdate(req);
        return ApiResponse.success(result);
    }

    //获取所有早教课程数据接口
    @IgnoreAuth
    @RequestMapping("/all")
    public ApiResponse<Shipin> shipinAll(@RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Shipin> shipinList = shipinService.findAll(sortProperty, orderType);
        return ApiResponse.success(shipinList);
    }

    //根据条件（字符类型模糊匹配查询）获取早教课程数据接口
    @IgnoreAuth
    @RequestMapping("/search")
    public ApiResponse<Shipin> shipinSearch(Shipin req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Shipin> shipinList = shipinService.find(req, sortProperty, orderType);
        return ApiResponse.success(shipinList);
    }

    //根据条件（字符类型完全匹配查询）获取早教课程数据接口
    @IgnoreAuth
    @RequestMapping("/searchByEqualTo")
    public ApiResponse<Shipin> shipinSearchByEqualTo(Shipin req, @RequestParam(defaultValue = "id", value = "sortProperty") String sortProperty, @RequestParam(defaultValue = "desc", value = "orderType") String orderType) {
        List<Shipin> shipinList = shipinService.findByEqualTo(req, sortProperty, orderType);
        return ApiResponse.success(shipinList);
    }

    //根据条件获取早教课程表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCount")
    public ApiResponse selectCount(Shipin req){
        Map<String, Object> params = new HashMap<>();
        setTongjiWhereParams(req, params);
        Integer result = shipinService.selectCount(params);
        return ApiResponse.success(result);
    }

    //根据条件获取早教课程表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSum/{columnName}")
    public ApiResponse selectSum(Shipin req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        Integer result = shipinService.selectSum(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取早教课程表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroup/{columnName}")
    public ApiResponse selectCountGroup(Shipin req, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = shipinService.selectCountGroup(params);
        return ApiResponse.success(result);
    }

    //根据字段分组获取早教课程表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroup/{xColumnName}/{yColumnName}")
    public ApiResponse selectSumGroup(Shipin req, @PathVariable("xColumnName") String xColumnName,@PathVariable("yColumnName") String yColumnName){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = shipinService.selectSumGroup(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取早教课程表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByDate/{columnName}/{dateType}")
    public ApiResponse selectCountGroupByDate(Shipin req, @PathVariable("columnName") String columnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("column", columnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = shipinService.selectCountGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据日期或时间分组获取早教课程表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByDate/{xColumnName}/{yColumnName}/{dateType}")
    public ApiResponse selectSumGroupByDate(Shipin req, @PathVariable("xColumnName") String xColumnName, @PathVariable("yColumnName") String yColumnName, @PathVariable("dateType") String dateType){
        Map<String, Object> params = new HashMap<>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("dateType", dateType);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = shipinService.selectSumGroupByDate(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取早教课程表count统计数据接口
    @IgnoreAuth
    @RequestMapping("/selectCountGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}")
    public ApiResponse selectCountGroupByFatherId(Shipin req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = shipinService.selectCountGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //根据父表列分组关联父表获取早教课程表按另一字段sum求和数据接口
    @IgnoreAuth
    @RequestMapping("/selectSumGroupByFatherId/{fatherTableName}/{fatherTableId}/{fatherTableColumn}/{columnName}")
    public ApiResponse selectSumGroupByFatherId(Shipin req, @PathVariable("fatherTableName") String fatherTableName, @PathVariable("fatherTableId") String fatherTableId, @PathVariable("fatherTableColumn") String fatherTableColumn, @PathVariable("columnName") String columnName){
        Map<String, Object> params = new HashMap<>();
        params.put("fatherTableName", fatherTableName);
        params.put("fatherTableId", fatherTableId);
        params.put("fatherTableColumn", fatherTableColumn);
        params.put("column", columnName);
        setTongjiWhereParams(req, params);
        List<Map<String, Object>> result = shipinService.selectSumGroupByFatherId(params);
        return ApiResponse.success(result);
    }

    //早教课程数据导出Excel接口
    @IgnoreAuth
    @RequestMapping("/exportExcel")
    public void exportExcel(HttpServletResponse response) throws IOException {
        List<Shipin> shipinList = shipinService.findAll();

        String[] headerCellList = {"id", "名称","封面","视频","类别","介绍","点击量","时间"};
        //excel表头为上面定义的字段注释
        Workbook wb = ExcelUtil.createWorkbook("早教课程表", headerCellList, shipinList, Shipin.class);
        //注释掉上面一行，解开下面这一行则表示excel表头为字段名称
//        Workbook wb=ExcelUtil.createWorkbook("早教课程表",null,shipinList,Shipin.class);

        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=export.xlsx");

        // 输出Excel文件到响应流
        OutputStream outputStream = response.getOutputStream();
        wb.write(outputStream);
        outputStream.flush();
    }

    //上传excel文件批量导入早教课程数据接口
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
                    List<Map> maps = ExcelUtil.analysisExcel(sheet, Shipin.class);
                    for (Map map : maps) {
                        Shipin shipin = BeanUtil.toBean(map, Shipin.class);
                        shipin.setId(null);
                        shipinService.saveOrUpdate(shipin);
                    }
                }
            }
            return ApiResponse.success("批量导入已完成");
        } catch (IOException e) {
            e.printStackTrace();
            return ApiResponse.failed("批量导入出错，请检查excel文件格式是否正确！");
        }
    }



    //按条件查询早教课程分页数据方法(模糊匹配查询)
    private PageData<Shipin> getPageList(Shipin req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Shipin> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Shipin> shipinList = shipinService.findPage(pageWrap);
        return shipinList;
    }

    //按条件查询早教课程分页数据方法(完全匹配查询)
    private PageData<Shipin> getPageListByEqualTo(Shipin req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Shipin> pageWrap = getPageWrap(req, pageNo, pageSize, sortProperty, orderType);
        PageData<Shipin> shipinList = shipinService.findPageByEqualTo(pageWrap);
        return shipinList;
    }

    //获取早教课程查询数据搜索条件
    private PageWrap<Shipin> getPageWrap(Shipin req, int pageNo, int pageSize, String sortProperty, String orderType) {
        PageWrap<Shipin> pageWrap = new PageWrap<>();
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

    private void setTongjiWhereParams(Shipin instance, Map<String, Object> params) {
        if (null != instance) {
        //名称biaoti
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            params.put("biaoti", instance.getBiaoti());
        }
        //封面image
        if (null != instance.getImage() && !instance.getImage().equals("")) {
            params.put("image", instance.getImage());
        }
        //视频video
        if (null != instance.getVideo() && !instance.getVideo().equals("")) {
            params.put("video", instance.getVideo());
        }
        //类别leibieid
        if (null != instance.getLeibieid()) {
            params.put("leibieid", instance.getLeibieid());
        }
        //介绍neirong
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            params.put("neirong", instance.getNeirong());
        }
        //点击量dianjicishu
        if (null != instance.getDianjicishu()) {
            params.put("dianjicishu", instance.getDianjicishu());
        }
        //时间shijian
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            params.put("shijian", instance.getShijian());
        }

        }
    }

}
