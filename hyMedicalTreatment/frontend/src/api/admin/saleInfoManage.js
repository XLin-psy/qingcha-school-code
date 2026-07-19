import {
  judgeDeleteResult,
  judgeAddResult,
  judgeQueryResult,
  judgeModifyResult,
} from "@/utils/app";
import request from "../../utils/request";
// import Qs from 'qs'

// 查询销售地点信息api
export function getSalePlaceInfo(pn, size, keyword = "") {
  // 检查pn和size参数是否有效
  let url = '/sales';
  if (pn && size && !isNaN(pn) && !isNaN(size)) {
    url = `/sales/${pn}/${size}`;
  }
  
  return request({
    url: url,
    method: "GET",
    params: {
      name: keyword,
    },
  }).then((res) => judgeQueryResult(res));
}
// 查询所有销售地点信息
export function getAllSalePlaceInfo() {
  return request({
    url: "/sales",
    method: "GET",
  });
}
// 新增销售地点api
export function addSalePlace(saleName, salePhone,lng,lat,address) {
  console.log(address)
  return request({
    url: "/sales",
    method: "POST",
    data: {
      saleName,
      salePhone,
      lng,
      lat,
      address
    },
  }).then((res) => judgeAddResult(res));
}
// 删除销售地点api
export function deleteSalePlace(saleId) {
  return request({
    url: `/sales/${saleId}`,
    method: "DELETE",
  }).then((res) => {
    judgeDeleteResult(res);
  });
}
// 修改销售地点api
export function modifySalePlaceInfo(saleId, saleName, salePhone) {
  return request({
    url: `/sales/${saleId}`,
    method: "PUT",
    data: {
      saleName,
      salePhone,
    },
  }).then((res) => {
    judgeModifyResult(res);
  });
}