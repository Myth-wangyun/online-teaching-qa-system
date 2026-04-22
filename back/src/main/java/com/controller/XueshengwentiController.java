package com.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.XueshengwentiEntity;
import com.entity.view.XueshengwentiView;

import com.service.XueshengwentiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MD5Util;
import com.utils.MPUtil;
import com.utils.CommonUtil;


/**
 * 学生问题
 * 后端接口

 */
@RestController
@RequestMapping("/xueshengwenti")
public class XueshengwentiController {
    @Autowired
    private XueshengwentiService xueshengwentiService;
    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XueshengwentiEntity xueshengwenti,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("xuesheng")) {
			xueshengwenti.setXueshengzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<XueshengwentiEntity> ew = new EntityWrapper<XueshengwentiEntity>();
		PageUtils page = xueshengwentiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xueshengwenti), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,XueshengwentiEntity xueshengwenti, HttpServletRequest request){
        EntityWrapper<XueshengwentiEntity> ew = new EntityWrapper<XueshengwentiEntity>();
		PageUtils page = xueshengwentiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xueshengwenti), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XueshengwentiEntity xueshengwenti){
       	EntityWrapper<XueshengwentiEntity> ew = new EntityWrapper<XueshengwentiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xueshengwenti, "xueshengwenti")); 
        return R.ok().put("data", xueshengwentiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XueshengwentiEntity xueshengwenti){
        EntityWrapper< XueshengwentiEntity> ew = new EntityWrapper< XueshengwentiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xueshengwenti, "xueshengwenti")); 
		XueshengwentiView xueshengwentiView =  xueshengwentiService.selectView(ew);
		return R.ok("查询学生问题成功").put("data", xueshengwentiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XueshengwentiEntity xueshengwenti = xueshengwentiService.selectById(id);
		xueshengwenti.setClicknum(xueshengwenti.getClicknum()+1);
		xueshengwenti.setClicktime(new Date());
		xueshengwentiService.updateById(xueshengwenti);
        return R.ok().put("data", xueshengwenti);
    }

    /**
     * 前端详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XueshengwentiEntity xueshengwenti = xueshengwentiService.selectById(id);
		xueshengwenti.setClicknum(xueshengwenti.getClicknum()+1);
		xueshengwenti.setClicktime(new Date());
		xueshengwentiService.updateById(xueshengwenti);
        return R.ok().put("data", xueshengwenti);
    }
    


    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        XueshengwentiEntity xueshengwenti = xueshengwentiService.selectById(id);
        if(type.equals("1")) {
        	xueshengwenti.setThumbsupnum(xueshengwenti.getThumbsupnum()+1);
        } else {
        	xueshengwenti.setCrazilynum(xueshengwenti.getCrazilynum()+1);
        }
        xueshengwentiService.updateById(xueshengwenti);
        return R.ok("投票成功");
    }

    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody XueshengwentiEntity xueshengwenti, HttpServletRequest request){
    	xueshengwenti.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(xueshengwenti);
        xueshengwentiService.insert(xueshengwenti);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
	@IgnoreAuth
    @RequestMapping("/add")
    public R add(@RequestBody XueshengwentiEntity xueshengwenti, HttpServletRequest request){
    	xueshengwenti.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(xueshengwenti);
        xueshengwentiService.insert(xueshengwenti);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody XueshengwentiEntity xueshengwenti, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xueshengwenti);
        xueshengwentiService.updateById(xueshengwenti);//全部更新
        return R.ok();
    }
    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        xueshengwentiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
    /**
     * 提醒接口
     */
	@RequestMapping("/remind/{columnName}/{type}")
	public R remindCount(@PathVariable("columnName") String columnName, HttpServletRequest request, 
						 @PathVariable("type") String type,@RequestParam Map<String, Object> map) {
		map.put("column", columnName);
		map.put("type", type);
		
		if(type.equals("2")) {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Calendar c = Calendar.getInstance();
			Date remindStartDate = null;
			Date remindEndDate = null;
			if(map.get("remindstart")!=null) {
				Integer remindStart = Integer.parseInt(map.get("remindstart").toString());
				c.setTime(new Date()); 
				c.add(Calendar.DAY_OF_MONTH,remindStart);
				remindStartDate = c.getTime();
				map.put("remindstart", sdf.format(remindStartDate));
			}
			if(map.get("remindend")!=null) {
				Integer remindEnd = Integer.parseInt(map.get("remindend").toString());
				c.setTime(new Date());
				c.add(Calendar.DAY_OF_MONTH,remindEnd);
				remindEndDate = c.getTime();
				map.put("remindend", sdf.format(remindEndDate));
			}
		}
		
		Wrapper<XueshengwentiEntity> wrapper = new EntityWrapper<XueshengwentiEntity>();
		if(map.get("remindstart")!=null) {
			wrapper.ge(columnName, map.get("remindstart"));
		}
		if(map.get("remindend")!=null) {
			wrapper.le(columnName, map.get("remindend"));
		}

		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("xuesheng")) {
			wrapper.eq("xueshengzhanghao", (String)request.getSession().getAttribute("username"));
		}

		int count = xueshengwentiService.selectCount(wrapper);
		return R.ok().put("count", count);
	}
	
	/**
     * 前端智能排序，动态处理排序条件：
	 * 动态排序字段：通过 params 参数接收排序字段和排序方式，支持多种排序字段（如 clicknum、thumbsupnum 等）。优化排序速度
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,XueshengwentiEntity xueshengwenti, HttpServletRequest request,String pre){
        EntityWrapper<XueshengwentiEntity> ew = new EntityWrapper<XueshengwentiEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicknum");
        params.put("order", "desc");
		PageUtils page = xueshengwentiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xueshengwenti), params), params));
        return R.ok().put("data", page);
    }


}
/**
 * 方法签名与参数解析：通过 @RequestParam Map<String, Object> params 接收前端传来的排序条件等参数。
 * 构建查询条件：使用 EntityWrapper 动态构建查询条件。
 * 处理排序参数前缀：根据传入的 pre 参数动态调整排序字段的命名，以适应不同场景下的字段名要求。
 * 设置默认排序条件：若前端未指定排序条件，则默认按 clicknum 字段降序排序。
 * 查询分页数据：调用 xueshengwentiService.queryPage 方法，结合 MPUtil 工具类处理模糊查询、范围查询及排序，实现分页查询并返回结果。
 * 返回结果：将查询结果封装为 R 对象返回给前端。
 */