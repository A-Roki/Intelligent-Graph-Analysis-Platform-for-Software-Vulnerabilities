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

<style type="text/css">
#viz {
	width: 100%;
	height: 800px;
	font: 22pt arial;
}
</style>

</head>
<body>
	<div class="app align-content-stretch d-flex flex-wrap">
		<div class="app-sidebar">
			<div class="logo">
				<a href="dashboard.jsp" class="logo-icon"> <span
					class="logo-text" style="white-space: nowrap;">洞察有道</span>
				</a>
				<div class="sidebar-user-switcher user-activity-online">
					<a href="#"> <img src="assets/images/avatars/avatar_1.png">
						<span class="activity-indicator"></span> <span
						class="user-info-text"> <br> <span
							class="user-state-info">RISS实验室 </span>
					</span>
					</a>
				</div>
			</div>
			<div class="app-menu">
				<!-- <ul class="accordion-menu">
					<li class="sidebar-title">工作台</li>
					<li class="active-page"><a href="dashboard.jsp" class="active">
							<i class="material-icons-two-tone">dashboard</i>概览
					</a></li>

					<li class="sidebar-title">任务</li>
					
					<li><a href="task-distribution.jsp"> <i
							class="material-icons-two-tone">reply_all</i>任务分发
					</a></li>
					<li><a href="all-tasks.jsp"> <i
							class="material-icons-two-tone">format_list_bulleted</i>所有任务
					</a></li>
					
					<li class="sidebar-title">数据集</li>
					
					<li><a href="datasets.jsp"> <i
							class="material-icons-two-tone">storage</i>漏洞数据集
					</a></li>
					<li><a href="analytics.jsp"> <i
							class="material-icons-two-tone">analytics</i>统计数据
					</a></li>
					
					<li class="sidebar-title">分析</li>
					
					<li><a href="code-analysis.jsp"> <i
							class="material-icons-two-tone">code</i>代码分析
					</a></li>
					<li><a href="detection.jsp"> <i
							class="material-icons-two-tone">bug_report</i>漏洞检测
					</a></li>
					<li><a href="knowledge-graph.jsp"> <i
							class="material-icons-two-tone">bubble_chart</i>知识图谱
					</a></li>
					
					<li class="sidebar-title">团队</li>
					<li><a href=""> <i class="material-icons-two-tone">groups</i>团队成员
							<i class="material-icons has-sub-menu">keyboard_arrow_right</i>
					</a>
						<ul class="sub-menu">
							<li><a href="members-teachers.jsp">教师</a></li>
							<li><a href="members-students.jsp">学生</a></li>
						</ul></li>
					<li class="sidebar-title">日志</li>
					<li><a href=""> <i class="material-icons-two-tone">content_paste</i>所有日志
							<i class="material-icons has-sub-menu">keyboard_arrow_right</i>
					</a>
						<ul class="sub-menu">
							<li><a href="log-login.jsp">登录日志</a></li>
							<li><a href="log-opreation.jsp">操作日志</a></li>
						</ul></li>
				</ul> -->
			</div>
		</div>
		<div class="app-container">
			<div class="app-header">
				<nav class="navbar navbar-light navbar-expand-lg">
					<div class="container-fluid">
						<div class="navbar-nav" id="navbarNav">
							<ul class="navbar-nav">
								<li class="nav-item"><a
									class="nav-link hide-sidebar-toggle-button" href="#"><i
										class="material-icons">first_page</i></a></li>
								<li class="nav-item dropdown hidden-on-mobile"><a
									class="nav-link dropdown-toggle" href="#"
									id="exploreDropdownLink" role="button"
									data-bs-toggle="dropdown" aria-expanded="false"> <i
										class="material-icons-outlined">explore</i>
								</a>
									<ul class="dropdown-menu dropdown-lg large-items-menu"
										aria-labelledby="exploreDropdownLink">
										<li>
											<h6 class="dropdown-header">协助</h6>
										</li>
										<li id="helpDropdown-li"></li>
									</ul></li>
							</ul>

						</div>
						<div class="d-flex">
							<ul class="navbar-nav">
								<li class="nav-item hidden-on-mobile"><a
									class="nav-link active" href="#">工作台</a></li>
								<li class="nav-item"><a id="tologout" class="nav-link"
									href="LogoutS"><i class="material-icons">logout</i></a></li>
							</ul>
						</div>
					</div>
				</nav>
			</div>
			<div class="app-content">
				<div class="content-wrapper">
					<div id="containerShow" class="col-xl-12">
						<div class="row">
							<div class="col-xl-9">
								<div class="card widget widget-action-list">
									<div id="viz"></div>
									<!-- <div style="display: flex; flex-flow: row;">
											
											<div id="CVEInfoShow" style="width: 30%; height: 400px;"></div>
										</div>
										
										<p style="color: #fff; font-size: 14px;">查询格式: CWE-xxxx
											CVE-xxxx-xxxx</p>
										关键词查询:
										<textarea rows="2" cols=50 id="keyword"></textarea>

										<input type="checkbox" id="strict_query" checked />严格查询
										<button id="mySearch">查询</button>
										<input type="submit" value="静止图谱" id="stabilize">
										<button id="reset">重置图谱</button> -->

								</div>
							</div>


							<div class="col-xl-3">
								<div class="card widget widget-action-list">
									<div class="card-body">
										<div class="d-flex align-items-center">
											<i class="material-icons text-primary align-middle m-r-sm">circle</i>
											<span class="p-h-sm">CWE</span>
										</div>
										<div class="d-flex align-items-center">
											<i class="material-icons text-danger align-middle m-r-sm">circle</i>
											<span class="p-h-sm">CVE</span>
										</div>
										<div class="d-flex align-items-center">
											<i class="material-icons text-success align-middle m-r-sm">circle</i>
											<span class="p-h-sm">抽取关键词</span>
										</div>
									</div>

								</div>

								<div class="card widget widget-action-list">
									<div class="card-body">

										<div class="row">
											<div class="input-group">
												<input type="text" id="keyword"
													class="form-control form-control-solid-bordered"
													placeholder="CWE-××× 或 CVE-×××">
												<button class="btn btn-primary" type="button" id="mySearch">
													<i class="material-icons no-m fs-5">search</i>
												</button>
											</div>
											<p class="text-muted d-block m-t-xxs"></p>

										</div>



										<div class="widget-connection-request-actions d-flex">
											<button type="button" id="reset"
												class="btn btn-primary btn-style-light flex-grow-1 m-r-xxs">
												<i class="material-icons">refresh</i>重置
											</button>
											<button type="button" id="stabilize"
												class="btn btn-warning btn-style-light flex-grow-1 m-l-xxs">
												<i class="material-icons">location_searching</i>静止
											</button>
										</div>

										<div id="CVEInfoShow" class="file-manager-group m-t-md" style="display:none;"></div>
									</div>

								</div>
							</div>




						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
	<div class="notification-toast top-right" id="notification-toast"></div>

	<!-- Javascripts -->
	<script src="assets/plugins/jquery/jquery-3.5.1.min.js"></script>
	<script src="assets/plugins/jquery/jquery.cookie.min.js"></script>
	<script src="assets/plugins/bootstrap/js/bootstrap.min.js"></script>
	<script src="assets/plugins/perfectscroll/perfect-scrollbar.min.js"></script>
	<script src="assets/plugins/pace/pace.min.js"></script>
	<script src="assets/plugins/apexcharts/apexcharts.min.js"></script>
	<script src="assets/js/main.min.js"></script>
	<script src="assets/js/custom.js"></script>
	<script src="assets/js/parts/generalMenu.js"></script>
	<script src="assets/js/parts/knowledge-graph.js"></script>
	<script src="assets/js/parts/knowledge-graph-neovis.js"></script>

</body>
</html>