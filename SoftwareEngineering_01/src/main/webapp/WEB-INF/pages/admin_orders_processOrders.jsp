<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<!DOCTYPE html>
<html>

<head>
    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <!-- 网页头像 -->
    <link rel="icon" type="image/png" sizes="16x16" href="../assets/images/favicon.ico">

    <title>订单总览</title>
    <!-- chartist CSS -->
    <link href="../assets/libs/chartist/dist/chartist.min.css" rel="stylesheet">
    <link href="../assets/libs/chartist-plugin-tooltips/dist/chartist-plugin-tooltip.css" rel="stylesheet">
    <link href="../dist/css/style.css" rel="stylesheet">
    <!-- This page CSS -->
    <link href="../dist/css/pages/dashboard1.css" rel="stylesheet">
    <!-- HTML5 Shim and Respond.js IE8 support of HTML5 elements and media queries -->
    <!-- WARNING: Respond.js doesn't work if you view the page via file:// -->
    <!--[if lt IE 9]>
    <script src="https://oss.maxcdn.com/libs/html5shiv/3.7.0/html5shiv.js"></script>
    <script src="https://oss.maxcdn.com/libs/respond.js/1.4.2/respond.min.js"></script>
    <![endif]-->
</head>

<body>
<div class="main-wrapper" id="main-wrapper">
    <!-- ============================================================== -->
    <!-- Preloader - style you can find in spinners.css -->
    <!-- ============================================================== -->
    <div class="preloader">
        <div class="loader">
            <div class="loader__figure"></div>
            <p class="loader__label">SEDesign</p>
        </div>
    </div>
    <!-- ============================================================== -->
    <!-- Preloader - style you can find in spinners.css -->
    <!-- ============================================================== -->
    <header class="topbar">
        <!-- ============================================================== -->
        <!-- Navbar scss in header.scss -->
        <!-- ============================================================== -->
        <nav>
            <div class="nav-wrapper">
                <!-- ============================================================== -->
                <!-- Logo you can find that scss in header.scss -->
                <!-- ============================================================== -->
                <!-- 左上LOGO开始 -->
                <a href="javascript:void(0)" class="brand-logo">
                        <span class="icon">
                            <img class="light-logo" src="../assets/images/logo-light-icon.png">
                            <img class="dark-logo" src="../assets/images/logo-icon.png">
                        </span>
                    <span class="text">
                            <img class="light-logo" src="../assets/images/logo-light-text.png">
                            <img class="dark-logo" src="../assets/images/logo-text.png">
                        </span>
                </a>
                <!-- 左上LOGO结束 -->
                <!-- ============================================================== -->
                <!-- Logo you can find that scss in header.scss -->
                <!-- ============================================================== -->
                <!-- ============================================================== -->
                <!-- Left topbar icon scss in header.scss -->
                <!-- ============================================================== -->
                <ul class="left">
                    <li class="hide-on-med-and-down">
                        <a href="javascript: void(0);" class="nav-toggle">
                            <span class="bars bar1"></span>
                            <span class="bars bar2"></span>
                            <span class="bars bar3"></span>
                        </a>
                    </li>
                    <li class="hide-on-large-only">
                        <a href="javascript: void(0);" class="sidebar-toggle">
                            <span class="bars bar1"></span>
                            <span class="bars bar2"></span>
                            <span class="bars bar3"></span>
                        </a>
                    </li>
                </ul>
                <!-- ============================================================== -->
                <!-- Right topbar icon scss in header.scss -->
                <!-- ============================================================== -->
                <ul class="right">
                    <!-- ============================================================== -->
                    <!-- Profile icon scss in header.scss -->
                    <!-- ============================================================== -->
                    <!-- 右上角用户开始 -->
                    <li><a class="dropdown-trigger" href="javascript: void(0);" data-target="user_dropdown"><img src="../assets/images/users/2.jpg" alt="user" class="circle profile-pic"></a>
                        <ul id="user_dropdown" class="mailbox dropdown-content dropdown-user">
                            <li>

                            </li>
                            <li role="separator" class="divider"></li>
                            <%--                            此处可以添加右上角功能内容--%>
                            <li role="separator" class="divider"></li>
                            <li><a href="/SoftwareEngineering_01_war_exploded"><i class="material-icons">power_settings_new</i>登出</a></li>
                        </ul>
                    </li>
                    <!-- 右上角用户结束 -->
                </ul>
            </div>
        </nav>
    </header>
    <!-- ============================================================== -->
    <!-- Sidebar scss in sidebar.scss -->
    <!-- ============================================================== -->
    <!-- 左侧菜单栏开始 -->
    <aside class="left-sidebar">
        <ul id="slide-out" class="sidenav">
            <li>
                <ul class="collapsible">
                    <li class="small-cap"><span class="hide-menu">订单管理</span></li>
                    <li>
                        <a href="javascript: void(0);" class="collapsible-header has-arrow"><i class="material-icons">receipt</i><span class="hide-menu"> 订单处理 </span></a>
                        <div class="collapsible-body">
                            <ul>
                                <li><a href="/SoftwareEngineering_01_war_exploded/orders/ProcessOrders"><i class="material-icons">adjust</i><span class="hide-menu">订单总览</span></a></li>
                                <li><a href="/SoftwareEngineering_01_war_exploded/orders/reservedOrders"><i class="material-icons">adjust</i><span class="hide-menu">已预订订单</span></a></li>
                                <li><a href="/SoftwareEngineering_01_war_exploded/orders/beganOrders"><i class="material-icons">adjust</i><span class="hide-menu">已开始订单</span></a></li>
                                <li><a href="/SoftwareEngineering_01_war_exploded/orders/returnedOrders"><i class="material-icons">adjust</i><span class="hide-menu">已归还订单</span></a></li>
                                <li><a href="/SoftwareEngineering_01_war_exploded/orders/finishedOrders"><i class="material-icons">adjust</i><span class="hide-menu">已结束订单</span></a></li>
                            </ul>
                        </div>
                    </li>
                    <li>
                        <a href="javascript: void(0);" class="collapsible-header has-arrow"><i class="material-icons">library_books</i><span class="hide-menu">违规订单处理</span></a>
                        <div class="collapsible-body">
                            <ul>
                                <li><a href="/SoftwareEngineering_01_war_exploded/record/allRecord"><i class="material-icons">adjust</i><span class="hide-menu">违规订单</span></a></li>
                            </ul>
                        </div>
                    </li>
                    <li class="small-cap"><span class="hide-menu">充电宝管理</span></li>
                    <li>
                        <a href="javascript: void(0);" class="collapsible-header has-arrow"><i class="material-icons">developer_board</i><span class="hide-menu"> 充电宝总览 </span></a>
                        <div class="collapsible-body">
                            <ul>
                                <li><a href="/SoftwareEngineering_01_war_exploded/battery/findAllBattery"><i class="material-icons">adjust</i><span class="hide-menu">充电宝总览</span></a></li>
                                <li><a href="/SoftwareEngineering_01_war_exploded/battery/findAvailableBattery"><i class="material-icons">adjust</i><span class="hide-menu">空闲充电宝</span></a></li>
                                <li><a href="/SoftwareEngineering_01_war_exploded/battery/findUsingBattery"><i class="material-icons">adjust</i><span class="hide-menu">已借出充电宝</span></a></li>
                                <li><a href="/SoftwareEngineering_01_war_exploded/battery/findUnusedBattery"><i class="material-icons">adjust</i><span class="hide-menu">不可使用的充电宝</span></a></li>
                            </ul>
                        </div>
                    </li>
                    <li class="small-cap"><span class="hide-menu">用户管理</span></li>
                    <li>
                        <a href="javascript: void(0);" class="collapsible-header has-arrow"><i class="material-icons">face</i><span class="hide-menu"> 用户总览 </span></a>
                        <div class="collapsible-body">
                            <ul>
                                <li><a href="/SoftwareEngineering_01_war_exploded/users/findNormalUsers"><i class="material-icons">adjust</i><span class="hide-menu">正常状态用户</span></a></li>
                                <li><a href="/SoftwareEngineering_01_war_exploded/users/findBannedUsers"><i class="material-icons">adjust</i><span class="hide-menu">已封禁用户</span></a></li>
                            </ul>
                        </div>
                    </li>
                </ul>
            </li>
        </ul>
    </aside>
    <!-- 左侧菜单栏结束 -->
    <!-- ============================================================== -->
    <!-- Sidebar scss in sidebar.scss -->
    <!-- ============================================================== -->
    <!-- ============================================================== -->
    <!-- Page wrapper scss in scafholding.scss -->
    <!-- ============================================================== -->

    <!-- 正文内容开始 -->

    <!-- ============================================================== -->
    <!-- Sidebar scss in sidebar.scss -->
    <!-- ============================================================== -->
    <!-- ============================================================== -->
    <!-- Page wrapper scss in scafholding.scss -->
    <!-- ============================================================== -->
    <div class="page-wrapper">
        <!-- ============================================================== -->
        <!-- Title and breadcrumb -->
        <!-- ============================================================== -->
        <!-- ============================================================== -->
        <!-- Container fluid scss in scafholding.scss -->
        <!-- ============================================================== -->
        <div class="container-fluid">
            <div class="row">
                <div class="col s12">
                    <div class="card">
                        <div class="card-content">
                            <h5 class="card-title">订单总览</h5>
                            <div class="row">
                                <!-- Column -->
                                <div class="col l3 m6">
                                    <div class="card danger-gradient">
                                        <div class="card-content">
                                            <div class="center-align">
                                                <a href="/SoftwareEngineering_01_war_exploded/battery/findAvailableBattery">
                                                <h3 class="white-text m-b-0">${AvailableBattery}</h3>
                                                <span class="white-text">剩余可用充电宝</span>
                                                </a>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                                <!-- Column -->
                                <!-- Column -->
                                <div class="col l3 m6">
                                    <div class="card info-gradient">
                                        <div class="card-content">
                                            <div class="center-align">
                                                <a href="/SoftwareEngineering_01_war_exploded/orders/reservedOrders">
                                                    <h3 class="white-text m-b-0">${ReserveOrders}</h3>
                                                    <span class="white-text">待确认订单</span>
                                                </a>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                                <!-- Column -->
                                <!-- Column -->
                                <div class="col l3 m6">
                                    <div class="card success-gradient">
                                        <div class="card-content">
                                            <div class="center-align">
                                                <a href="/SoftwareEngineering_01_war_exploded/orders/beganOrders">
                                                    <h3 class="white-text m-b-0">${BeginOrders}</h3>
                                                    <span class="white-text">待归还订单</span>
                                                </a>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                                <!-- Column -->
                                <!-- Column -->
                                <div class="col l3 m6">
                                    <div class="card warning-gradient">
                                        <div class="card-content">
                                            <div class="center-align">
                                                <a href="/SoftwareEngineering_01_war_exploded/orders/returnedOrders">
                                                    <h3 class="white-text m-b-0">${ReturnOrders}</h3>
                                                    <span class="white-text">待支付订单</span>
                                                </a>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                                <!-- Column -->
                            </div>
                            <div class="table-responsive">
                                <table id="zero_config" class="table table-striped table-bordered">
                                    <thead>
                                    <tr>
                                        <th>订单状态</th>
                                        <th>订单ID</th>
                                        <th>充电宝编号</th>
                                        <th>订单用户</th>
                                        <th>订单开始时间</th>
                                    </tr>
                                    </thead>
                                    <tbody>
                                    <c:forEach items="${ProcessOrdersList}" var="orders">
                                        <tr>
                                            <td><span class="label label-success">${orders.order_state}</span></td>
                                            <td>${orders.order_id }</td>
                                            <td>${orders.battery_id}</td>
                                            <td>${orders.user_name}</td>
                                            <td><fmt:formatDate value="${orders.order_begin}" pattern="yyyy-MM-dd HH:mm:ss"/></td>
                                        </tr>
                                    </c:forEach>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <!-- ============================================================== -->
        <!-- Container fluid scss in scafholding.scss -->
        <!-- ============================================================== -->
        <footer class="center-align m-b-30">All Rights Reserved by seproject Database. Designed and Developed by SEDesign.</footer>
    </div>
    <!-- ============================================================== -->
    <!-- Page wrapper scss in scafholding.scss -->
    <!-- ============================================================== -->
    <!-- 正文内容结束 -->
    <!-- ============================================================== -->
    <!-- Right Sidebar -->
    <!-- ============================================================== -->
    <!-- 右下角设置开始 -->
    <a href="#" data-target="right-slide-out" class="sidenav-trigger right-side-toggle btn-floating btn-large waves-effect waves-light red"><i class="material-icons">settings</i></a>
    <aside class="right-sidebar">
        <!-- Right Sidebar -->
        <ul id="right-slide-out" class="sidenav right-sidenav p-t-10">
            <li>
                <div class="row">

                    <!-- 填充位置用 -->
                    <div class="col s12">
                        <!-- Tabs -->
                        <ul class="tabs">
                            <li class="tab col s4"></li>
                            <li class="tab col s4"></li>
                            <li class="tab col s4"></li>
                        </ul>
                        <!-- Tabs -->
                    </div>


                    <!-- Setting -->
                    <div id="settings" class="col s12">
                        <div class="m-t-10 p-10 b-b">
                            <h6 class="font-medium">页面外观</h6>
                            <ul class="m-t-15">
                                <li class="m-b-10">
                                    <label>
                                        <input type="checkbox" name="theme-view" id="theme-view" />
                                        <span>Dark Theme</span>
                                    </label>
                                </li>
                                <li class="m-b-10">
                                    <label>
                                        <input type="checkbox" class="nav-toggle" name="collapssidebar" id="collapssidebar" />
                                        <span>Collapse Sidebar</span>
                                    </label>
                                </li>
                                <li class="m-b-10">
                                    <label>
                                        <input type="checkbox" name="sidebar-position" id="sidebar-position" />
                                        <span>Fixed Sidebar</span>
                                    </label>
                                </li>
                                <li class="m-b-10">
                                    <label>
                                        <input type="checkbox" name="header-position" id="header-position" />
                                        <span>Fixed Header</span>
                                    </label>
                                </li>
                                <li class="m-b-10">
                                    <label>
                                        <input type="checkbox" name="boxed-layout" id="boxed-layout" />
                                        <span>Boxed Layout</span>
                                    </label>
                                </li>
                            </ul>
                        </div>
                        <div class="p-10 b-b">
                            <!-- Logo BG -->
                            <h6 class="font-medium">LOGO 颜色</h6>
                            <ul class="m-t-15 theme-color">
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-logobg="skin1"></a></li>
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-logobg="skin2"></a></li>
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-logobg="skin3"></a></li>
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-logobg="skin4"></a></li>
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-logobg="skin5"></a></li>
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-logobg="skin6"></a></li>
                            </ul>
                            <!-- Logo BG -->
                        </div>
                        <div class="p-10 b-b">
                            <!-- Navbar BG -->
                            <h6 class="font-medium">顶部颜色</h6>
                            <ul class="m-t-15 theme-color">
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-navbarbg="skin1"></a></li>
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-navbarbg="skin2"></a></li>
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-navbarbg="skin3"></a></li>
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-navbarbg="skin4"></a></li>
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-navbarbg="skin5"></a></li>
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-navbarbg="skin6"></a></li>
                            </ul>
                            <!-- Navbar BG -->
                        </div>
                        <div class="p-10 b-b">
                            <!-- Logo BG -->
                            <h6 class="font-medium">侧边颜色</h6>
                            <ul class="m-t-15 theme-color">
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-sidebarbg="skin1"></a></li>
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-sidebarbg="skin2"></a></li>
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-sidebarbg="skin3"></a></li>
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-sidebarbg="skin4"></a></li>
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-sidebarbg="skin5"></a></li>
                                <li class="theme-item"><a href="javascript:void(0)" class="theme-link" data-sidebarbg="skin6"></a></li>
                            </ul>
                            <!-- Logo BG -->
                        </div>
                    </div>
                </div>
            </li>
        </ul>
    </aside>
    <div class="chat-windows "></div>
    <!-- 右下角设置结束 -->
    <!-- ============================================================== -->
    <!-- Right Sidebar -->
    <!-- ============================================================== -->
</div>
</div>
<!-- ============================================================== -->
<!-- All Required js -->
<!-- ============================================================== -->
<script src="../assets/libs/jquery/dist/jquery.min.js"></script>
<script src="../dist/js/materialize.min.js"></script>
<script src="../assets/libs/perfect-scrollbar/dist/js/perfect-scrollbar.jquery.min.js"></script>
<!-- ============================================================== -->
<!-- Apps -->
<!-- ============================================================== -->
<script src="../dist/js/app.js"></script>
<script src="../dist/js/app.init.js"></script>
<script src="../dist/js/app-style-switcher.js"></script>
<!-- ============================================================== -->
<!-- Custom js -->
<!-- ============================================================== -->
<script src="../dist/js/custom.min.js"></script>
<!-- ============================================================== -->
<!-- This page plugin js -->
<!-- ============================================================== -->
<script src="../assets/libs/chartist/dist/chartist.min.js"></script>
<script src="../assets/libs/chartist-plugin-tooltips/dist/chartist-plugin-tooltip.min.js"></script>
<script src="../assets/extra-libs/sparkline/sparkline.js"></script>
<script src="../dist/js/pages/dashboards/dashboard1.js"></script>
</body>

</html>