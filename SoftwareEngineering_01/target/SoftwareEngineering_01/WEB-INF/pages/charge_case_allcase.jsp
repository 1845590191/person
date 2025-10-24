<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<!DOCTYPE html>
<html>

<head>
    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" type="image/png" sizes="16x16" href="../assets/images/favicon.ico">
    <title>负责人</title>
    <link href="../dist/css/style.css" rel="stylesheet">
    <!-- This page CSS -->
    <link href="../assets/libs/jquery-steps/jquery.steps.css" rel="stylesheet">
    <link href="../assets/libs/jquery-steps/steps.css" rel="stylesheet">
    <!-- This page CSS -->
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
                            <li><a href="${pageContext.request.contextPath}/users/logout"><i class="material-icons">power_settings_new</i>登出</a></li>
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
                    <li class="small-cap"><span class="hide-menu">场地管理</span></li>
                    <li>
                        <a href="javascript: void(0);" class="collapsible-header has-arrow"><i class="material-icons">content_copy</i><span class="hide-menu"> 充电设备管理 </span></a>
                        <div class="collapsible-body">
                            <ul>
                                <li><a href="${pageContext.request.contextPath}/case/allavacase"><i class="material-icons">adjust</i><span class="hide-menu">充电箱总览</span></a></li>
                                <li><a href="${pageContext.request.contextPath}/case/damagecase"><i class="material-icons">adjust</i><span class="hide-menu">待维修的充电箱</span></a></li>
                                <li><a href="${pageContext.request.contextPath}/record/findAllCaseManacord"><i class="material-icons">adjust</i><span class="hide-menu">充电箱日志</span></a></li>
                                <li><a href="${pageContext.request.contextPath}/record/toAddCaseManarecord"><i class="material-icons">adjust</i><span class="hide-menu">创建新日志</span></a></li>
                            </ul>
                        </div>
                    </li>
                    <li>
                        <a href="javascript: void(0);" class="collapsible-header has-arrow"><i class="material-icons">content_copy</i><span class="hide-menu"> 充电宝管理 </span></a>
                        <div class="collapsible-body">
                            <ul>
                                <li><a href="${pageContext.request.contextPath}/case/allavabattery"><i class="material-icons">adjust</i><span class="hide-menu">充电宝总览</span></a></li>
                                <li><a href="${pageContext.request.contextPath}/case/findUnusedBattery"><i class="material-icons">adjust</i><span class="hide-menu">待维修的充电宝</span></a></li>
                                <li><a href="${pageContext.request.contextPath}/record/findAllBatteryManacord"><i class="material-icons">adjust</i><span class="hide-menu">充电宝日志</span></a></li>
                                <li><a href="${pageContext.request.contextPath}/record/toAddBatteryManarecord"><i class="material-icons">adjust</i><span class="hide-menu">创建新日志</span></a></li>
                            </ul>
                        </div>
                    </li>
                    <li>
                        <a href="javascript: void(0);" class="collapsible-header has-arrow"><i class="material-icons">content_copy</i><span class="hide-menu"> 申请管理 </span></a>
                        <div class="collapsible-body">
                            <ul>
                                <li><a href="${pageContext.request.contextPath}/record/passapplireword"><i class="material-icons">adjust</i><span class="hide-menu">查看所有申请记录</span></a></li>
                                <li><a href="${pageContext.request.contextPath}/record/reviewrecord"><i class="material-icons">adjust</i><span class="hide-menu">查看待审核申请记录</span></a></li>
                                <li><a href="${pageContext.request.contextPath}/case/toaddapplirecord"><i class="material-icons">adjust</i><span class="hide-menu">创建新申请</span></a></li>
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

    <%--正文部分开始--%>
    <!-- ============================================================== -->
    <!-- Page wrapper scss in scafholding.scss -->
    <!-- ============================================================== -->
    <div class="page-wrapper">
        <!-- ============================================================== -->
        <!-- Title and breadcrumb -->
        <!-- ============================================================== -->
        <div class="page-titles">
            <div class="d-flex align-items-center">
                <h5 class="font-medium m-b-0">管理充电箱</h5>
                <div class="custom-breadcrumb ml-auto">
                    <a href="${pageContext.request.contextPath}/case/chargemaininfo" class="breadcrumb"><h5>主页</h5></a>
                </div>
            </div>
        </div>
        <!-- ============================================================== -->
        <!-- Container fluid scss in scafholding.scss -->
        <!-- ============================================================== -->
        <div class="container-fluid">
            <div class="row">
                <div class="col s12">
                    <div class="card">
                        <div class="card-content">
                            <h5 class="card-title">充电箱信息总览</h5>
                            <div class="table-responsive">
                                <table id="zero_config" class="table table-striped table-bordered">
                                    <thead>
                                    <tr>
                                        <th>充电箱状态</th>
                                        <th>充电箱编号</th>
                                        <th>充电箱仓位状态</th>
                                        <th>充电箱位置</th>
                                    </tr>
                                    </thead>
                                    <tbody>
                                    <c:forEach items="${AllcasesList}" var="chargecase">
                                        <tr>
                                            <td><span class="label label-success">${chargecase.chargecase_state}</span></td>
                                            <td>${chargecase.chargecase_id}</td>
                                            <td>${chargecase.chargecase_postate}</td>
                                            <td>${chargecase.chargecase_position}</td>
                                            <td>
                                                <a href="${pageContext.request.contextPath}/case/setChargecaseDamage?chargecase_id=${chargecase.chargecase_id}">报修</a>
                                            </td>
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
    <%--正文部分结束--%>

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
<script src="../assets/libs/jquery-steps/build/jquery.steps.min.js"></script>
<script src="../assets/libs/jquery-validation/dist/jquery.validate.min.js"></script>
<script>
    //Basic Example
    $("#example-basic").steps({
        headerTag: "h3",
        bodyTag: "section",
        transitionEffect: "slideLeft",
        autoFocus: true
    });

    // Basic Example with form
    var form = $("#example-form");
    form.validate({
        errorPlacement: function errorPlacement(error, element) { element.before(error); },
        rules: {
            confirm: {
                equalTo: "#password"
            }
        }
    });
    form.children("div").steps({
        headerTag: "h3",
        bodyTag: "section",
        transitionEffect: "slideLeft",
        onStepChanging: function(event, currentIndex, newIndex) {
            form.validate().settings.ignore = ":disabled,:hidden";
            return form.valid();
        },
        onFinishing: function(event, currentIndex) {
            form.validate().settings.ignore = ":disabled";
            return form.valid();
        },
        onFinished: function(event, currentIndex) {
            alert("Submitted!");
        }
    });

    // Advance Example

    var form = $("#example-advanced-form").show();

    form.steps({
        headerTag: "h3",
        bodyTag: "fieldset",
        transitionEffect: "slideLeft",
        onStepChanging: function(event, currentIndex, newIndex) {
            // Allways allow previous action even if the current form is not valid!
            if (currentIndex > newIndex) {
                return true;
            }
            // Forbid next action on "Warning" step if the user is to young
            if (newIndex === 3 && Number($("#age-2").val()) < 18) {
                return false;
            }
            // Needed in some cases if the user went back (clean up)
            if (currentIndex < newIndex) {
                // To remove error styles
                form.find(".body:eq(" + newIndex + ") label.error").remove();
                form.find(".body:eq(" + newIndex + ") .error").removeClass("error");
            }
            form.validate().settings.ignore = ":disabled,:hidden";
            return form.valid();
        },
        onStepChanged: function(event, currentIndex, priorIndex) {
            // Used to skip the "Warning" step if the user is old enough.
            if (currentIndex === 2 && Number($("#age-2").val()) >= 18) {
                form.steps("next");
            }
            // Used to skip the "Warning" step if the user is old enough and wants to the previous step.
            if (currentIndex === 2 && priorIndex === 3) {
                form.steps("previous");
            }
        },
        onFinishing: function(event, currentIndex) {
            form.validate().settings.ignore = ":disabled";
            return form.valid();
        },
        onFinished: function(event, currentIndex) {
            alert("Submitted!");
        }
    }).validate({
        errorPlacement: function errorPlacement(error, element) { element.before(error); },
        rules: {
            confirm: {
                equalTo: "#password-2"
            }
        }
    });

    // Dynamic Manipulation
    $("#example-manipulation").steps({
        headerTag: "h3",
        bodyTag: "section",
        enableAllSteps: true,
        enablePagination: false
    });

    //Vertical Steps

    $("#example-vertical").steps({
        headerTag: "h3",
        bodyTag: "section",
        transitionEffect: "slideLeft",
        stepsOrientation: "vertical"
    });

    //Custom design form example
    $(".tab-wizard").steps({
        headerTag: "h6",
        bodyTag: "section",
        transitionEffect: "fade",
        titleTemplate: '<span class="step">#index#</span> #title#',
        labels: {
            finish: "Submit"
        }
    });


    var form = $(".validation-wizard").show();

    $(".validation-wizard").steps({
        headerTag: "h6",
        bodyTag: "section",
        transitionEffect: "fade",
        titleTemplate: '<span class="step">#index#</span> #title#',
        labels: {
            finish: "Submit"
        },
        onStepChanging: function(event, currentIndex, newIndex) {
            return currentIndex > newIndex || !(3 === newIndex && Number($("#age-2").val()) < 18) && (currentIndex < newIndex && (form.find(".body:eq(" + newIndex + ") label.error").remove(), form.find(".body:eq(" + newIndex + ") .error").removeClass("error")), form.validate().settings.ignore = ":disabled,:hidden", form.valid())
        },
        onFinishing: function(event, currentIndex) {
            return form.validate().settings.ignore = ":disabled", form.valid()
        },
        onFinished: function(event, currentIndex) {
            swal("Form Submitted!", "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed lorem erat eleifend ex semper, lobortis purus sed.");
        }
    }), $(".validation-wizard").validate({
        ignore: "input[type=hidden]",
        errorClass: "text-danger",
        successClass: "text-success",
        highlight: function(element, errorClass) {
            $(element).removeClass(errorClass)
        },
        unhighlight: function(element, errorClass) {
            $(element).removeClass(errorClass)
        },
        errorPlacement: function(error, element) {
            error.insertAfter(element)
        },
        rules: {
            email: {
                email: !0
            }
        }
    })
</script>
</body>

</html>
