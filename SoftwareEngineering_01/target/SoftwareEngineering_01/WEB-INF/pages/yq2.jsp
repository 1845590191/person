<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
    String path = request.getContextPath();
    String basePath = request.getScheme() + "://"
            + request.getServerName() + ":" + request.getServerPort()
            + path + "/";
%>
<html>
<head>
    <meta charset="UTF-8">
    <title>调用接口的疫情地图</title>
</head>
<body>
<div ref="fymapbox" style="height: 810px; width: 1240px" class="fymp" id="main"></div>
</body>

<script src="https://cdn.bootcdn.net/ajax/libs/jquery/3.6.0/jquery.min.js"></script>
<script src="https://cdn.bootcdn.net/ajax/libs/echarts/5.0.0/echarts.min.js"></script>
<script src="../../js/china.js"></script>

<script>
    const option = {
        title : {
            text : "最新疫情地图" , //显示标题
            textStyle : {
                fontSize : 14
            }
        } ,
        tooltip : {
            // 触发类型  数据项图形触发，主要在散点图，饼图等无类目轴的图表中使用。
            trigger : 'item'
        } ,
        series : [ {
            name : "确诊人数" , //鼠标移动提示文字
            type : "map" ,
            map : "china" , //渲染中国地图
            label : {
                //控制显示对于地区的汉字
                show : true ,
                color : "#545454" , //控制地区名的字体颜色
                fontSize : 10
            } ,
            itemStyle : {
                areaColor : "#fff" , //设置地图背景色
                borderColor : "#33ccff" , //设置地图边线颜色
            } ,
            roam : false , //支持滚轮放大缩小 以及拖拽
            zoom : 1.2 , //控制地图的放大和缩小
            emphasis : {
                //控制鼠标滑过之后的背景色和字体颜色
                label : {
                    color : "#000" ,
                    fontSize : 12 ,
                } ,
                itemStyle : {
                    areaColor : "#33ccff" ,
                    borderColor : "#33ccff" ,
                } ,
            } ,
            data : [] ,
        } , ] ,
        visualMap : [ {
            type : "piecewise" ,
            show : true ,
            itemWidth : 10 ,
            itemHeight : 10 ,
            left : "left" ,
            textGap : 1 ,
            itemGap : 2 ,
            pieces : [
                //分段
                { min : 10000 } ,
                { min : 1000 , max : 9999 } ,
                { min : 100 , max : 999 } ,
                { min : 10 , max : 99 } ,
                { min : 0 , max : 9 } ,
                { min : 0 , max : 0 } ,
            ] ,
            //  orient:'horizontal', //修改横向显示 默认垂直显示
            inRange : {
                symbol : "rect" , //显示数据方块小图标形状
                color : [ "#e2ecf5" , "#ed4343" ] , // 显示颜色
            } ,
        } , ] ,
    };

    // 页面元素加载完成后执行的事件
    window.onload = function () {
        // 1 获取 盒子对象
        var mychart = echarts.init ( document.getElementById ( 'main' ) );
        // 2 调用ajax 获取接口数据
        $.ajax ( {
            //请求地址
            url : `https://interface.sina.cn/news/wap/fymap2020_data.d.json` ,
            // 请求方式
            type : 'get',
            // 定义后台返回的数据类型
            dataType : 'jsonp' , // 请求方式为jsonp
            //请求成功后调用的回调函数
            success : function ( res ) {
                console.log ( res );
                let list = res.data.list.map ( ( item ) => ( {
                    name : item.name ,
                    value : item.econNum ,
                } ) );
                option.series[ 0 ].data = list; //将数据赋给series里面的data然后进行渲染
                // 设置
                mychart.setOption ( option,this.callback )

            }
        } );
    };
</script>

<style>
    .fymp {
        background-color: #ffffff;
        border: 1px solid #bbb;
        border-radius: 10px;
        margin: 50px auto;
    }
</style>
</html>

