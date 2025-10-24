<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html lang="zxx">

<head>
	<title>登录</title>
	<!-- Meta tag Keywords -->
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<meta charset="UTF-8" />
	<meta name="keywords" content=""/>
	<!-- 网页头像 -->
	<link rel="icon" type="image/png" sizes="16x16" href="../assets/images/favicon.ico">
	<script>
		addEventListener("load", function () {
			setTimeout(hideURLbar, 0);
		}, false);

		function hideURLbar() {
			window.scrollTo(0, 1);
		}
	</script>
	<!-- Meta tag Keywords -->
	<!-- css files -->
	<link rel="stylesheet" href="../dist/css/style_login.css" type="text/css" media="all" />
	<!-- Style-CSS -->
	<link rel="stylesheet" href="../dist/css/fontawesome-all.css">
	<!-- Font-Awesome-Icons-CSS -->
	<!-- //css files -->
	<!-- web-fonts -->
	<link href="http://maxcdn.bootstrapcdn.com/css?family=Josefin+Sans:100,100i,300,300i,400,400i,600,600i,700,700i" rel="stylesheet">
	<link href="http://maxcdn.bootstrapcdn.com/css?family=Open+Sans:300,300i,400,400i,600,600i,700,700i,800,800i" rel="stylesheet">
	<!-- //web-fonts -->
</head>

<body>
	<!-- bg effect -->
	<div id="bg">
		<canvas></canvas>
		<canvas></canvas>
		<canvas></canvas>
	</div>
	<!-- //bg effect -->
	<!-- title -->
	<h1>登录界面</h1>
	<!-- //title -->
	<!-- content -->
	<div class="sub-main-w3">
		<form action="/SoftwareEngineering_01_war_exploded/users/login" method="post">
			<h2>欢迎来到校园宝！
				<i class="fas fa-level-down-alt"></i>
			</h2>
			<div class="form-style-agile">
				<label>
					<i class="fas fa-user"></i>
					学号
				</label>
				<input placeholder="学号" name="user_name" type="text" required="">
			</div>
			<div class="form-style-agile">
				<label>
					<i class="fas fa-unlock-alt"></i>
					密码
				</label>
				<input placeholder="密码" name="user_pwd" type="password" required="">
			</div>
			<font color="red">${requestScope.message}</font>
			<!-- checkbox -->
			<div class="wthree-text">
				<ul>
					<li>
							<a href="/SoftwareEngineering_01_war_exploded/users/register">还没有账号？快去注册一个吧！</a>
					</li>
				</ul>
			</div>
			<!-- //checkbox -->
			<input type="submit" value="登录！">
		</form>
	</div>
	<!-- //content -->

	<!-- copyright -->
	<div class="footer">
		<p>Copyright &copy; 2022/11/28 SoftWare Engineering Design.</p>
	</div>
	<!-- //copyright -->

	<!-- Jquery -->
	<script src="../dist/js/jquery-3.3.1.min.js"></script>
	<!-- //Jquery -->

	<!-- effect js -->
	<script src="../dist/js/canva_moving_effect.js"></script>
	<!-- //effect js -->

</body>

</html>