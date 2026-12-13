<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="zh-cn">
<head>
<meta charset="utf-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta name="description" content="洞察有道——软件漏洞挖掘与分析平台">
<meta name="keywords" content="洞察有道 软件漏洞 挖掘 分析">
<meta name="author" content="曹裕豪; 杨昕业; 魏颖; 曹思聪">

<!-- Title -->
<title></title>

<!-- Styles -->
<link href="assets/css/TEXT1.css" rel="stylesheet">
<link href="assets/css/TEXT2.css" rel="stylesheet">
<link href="assets/css/TEXT3.css" rel="stylesheet">
<link href="assets/plugins/bootstrap/css/bootstrap.min.css"
	rel="stylesheet">
<link href="assets/plugins/perfectscroll/perfect-scrollbar.css"
	rel="stylesheet">
<link href="assets/plugins/pace/pace.css" rel="stylesheet">


<!-- Theme Styles -->
<link href="assets/css/main.min.css" rel="stylesheet">
<link href="assets/css/custom.css" rel="stylesheet">

<link rel="icon" type="image/png" sizes="32x32"
	href="assets/images/RISS_ICON.png" />
<link rel="icon" type="image/png" sizes="16x16"
	href="assets/images/RISS_ICON.png" />

</head>
<body>
	<div
		class="app app-auth-sign-in align-content-stretch d-flex flex-wrap justify-content-end">
			<video autoplay muted loop poster="polina.jpg"
				style="position: fixed; top: 50%; left: 25%; max-width: 100%; max-height: 120%; width: auto; height: auto; z-index: -100; -ms-transform: translateX(-50%) translateY(-50%); -moz-transform: translateX(-50%) translateY(-50%); -webkit-transform: translateX(-50%) translateY(-50%); transform: translateX(-50%) translateY(-50%); background: url(polina.jpg) no-repeat; background-size: cover;">

				<source src="https://data.dingdang.tech/ShowingFiles/DCYD/BUGBKG_LOOP_SQURE.mp4"
					type="video/mp4">

			</video>
		<div class="app-auth-container">
			<div class="logo">
				<a href="login.jsp" class="titleText"></a>
			</div>
			<p class="auth-description">
				使用手机号码和密码登录。<br> 如有疑问，<a href="mailto:lilibojsi@126.com">联系我们</a>获取帮助。
			</p>

			<div class="auth-credentials m-b-xxl">
				<label for="userName" class="form-label">手机号码</label> <input
					id="userName" type="text" class="form-control m-b-md"
					aria-describedby="Account" placeholder="手机号码"> <label
					for="signInPassword" class="form-label">密码</label> <input
					type="password" class="form-control" id="signInPassword"
					aria-describedby="signInPassword" placeholder="">
			</div>
			<div class="auth-submit">
				<button id="login" type="button" class="btn btn-primary">登录</button>
				<a href="forget.jsp" class="auth-forgot-password float-end">修改密码</a>
			</div>
			<div class="notification-toast top-right" id="notification-toast"></div>
			<div class="divider"></div>
			<div class="auth-alts">
				<a id="loginbywechat" href="#" class="auth-alts-wechat"></a>
			</div>
		</div>
	</div>

	<!-- Javascripts -->
	<script src="assets/plugins/jquery/jquery-3.5.1.min.js"></script>
	<script src="assets/plugins/jquery/jquery.cookie.min.js"></script>
	<script src="assets/plugins/bootstrap/js/bootstrap.min.js"></script>
	<script src="assets/plugins/perfectscroll/perfect-scrollbar.min.js"></script>
	<script src="assets/plugins/pace/pace.min.js"></script>
	<script src="assets/js/main.min.js"></script>
	<script src="assets/js/custom.js"></script>
	<script src="assets/js/parts/login.js"></script>

</body>
</html>