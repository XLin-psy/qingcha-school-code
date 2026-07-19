import {
    getSalePlaceInfo,
    addSalePlace,
    deleteSalePlace,
    modifySalePlaceInfo,
    getAllSalePlaceInfo,
} from "@/api/admin/saleInfoManage";

const state = {
    salePlaceInfo: {}, //销售地点信息
    saleAllPlaceInfo: {},
};
const mutations = {
    GET_SALE_PLACE_INFO(state, payload) {
        state.salePlaceInfo = payload;
    },
    GET_ALL_SALE_PLACE_INFO(state, payload) {
        state.saleAllPlaceInfo = payload;
    },
};
const actions = {
    // 销售地点信息分页，关键字查询
    getSalePlaceInfo({commit}, payload) {
        // 从payload中提取参数并提供默认值
        const { pn = 1, size = 5, keyword = '' } = payload || {};
        
        // 确保pn和size是有效的数字
        const pageNumber = typeof pn === 'number' && !isNaN(pn) && pn > 0 ? pn : 1;
        const pageSize = typeof size === 'number' && !isNaN(size) && size > 0 ? size : 5;
        
        // 调用API时传递处理后的有效参数
        getSalePlaceInfo(pageNumber, pageSize, keyword).then((res) => {
            if (res) {
                commit("GET_SALE_PLACE_INFO", res.data.data.salePageInfo);
            }
        });
    },
    // 新增销售地点
    addSalePlace({dispatch}, payload) {
        // 提取参数并提供默认值
        const { saleName, salePhone, lng, lat, address, size } = payload || {};
        
        // 调用API时只传递有效的参数
        addSalePlace(saleName, salePhone, lng, lat, address).then((res) => {
            // 确保res和res.data.data存在
            if (res && res.data && res.data.data) {
                // 新增之后跳转到最后一页，确保pn有值
                const pn = res.data.data.pages || 1;
                dispatch("getSalePlaceInfo", {pn, size: size || 5});
            } else {
                // 如果返回数据不完整，默认跳转到第一页
                dispatch("getSalePlaceInfo", {pn: 1, size: size || 5});
            }
            dispatch("getAllSalePlaceInfo");
        }).catch(error => {
            console.error("添加销售地点失败:", error);
            // 出错时也确保刷新列表
            dispatch("getSalePlaceInfo", {pn: 1, size: size || 5});
        });
    },
    // 删除销售地点信息
    deleteSalePlace({dispatch}, {saleId, pn, size, keyword}) {
        deleteSalePlace(saleId).then(() => {
            dispatch("getSalePlaceInfo", {pn, size, keyword});
            dispatch("getAllSalePlaceInfo");
        });
    },
    // 修改销售地点信息
    modifySalePlaceInfo(
        {dispatch},
        {saleId, saleName, salePhone, pn, size, keyword}
    ) {
        modifySalePlaceInfo(saleId, saleName, salePhone).then(() => {
            dispatch("getSalePlaceInfo", {pn, size, keyword});
            dispatch("getAllSalePlaceInfo");
        });
    },
    // 获取所有销售地点
    getAllSalePlaceInfo({commit}) {
        getAllSalePlaceInfo().then((res) => {
            commit("GET_ALL_SALE_PLACE_INFO", res.data.data.salePageInfo);
        });
    },
};
export default {
    namespaced: true,
    state,
    mutations,
    actions,
};