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
	<div class="app align-content-stretch d-flex flex-wrap">
		<div class="app-sidebar">
			<div class="logo">
				<a href="dashboard.jsp" class="logo-icon"> <span
					class="logo-text" style="white-space: nowrap;">洞察有道</span>
				</a>
				<div class="sidebar-user-switcher user-activity-online">
					<a href="#"> <img src="assets/images/avatars/avatar_1.png"> <span
						class="activity-indicator"></span> <span class="user-info-text">
							<br> <span class="user-state-info">RISS实验室
						</span> </span>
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
							<div class="col-xl-4">
								<div class="card widget widget-stats">
									<div class="card-body">
										<div class="widget-stats-container d-flex">
											<div class="widget-stats-icon widget-stats-icon-primary">
												<i class="material-icons-outlined">description</i>
											</div>
											<div class="widget-stats-content flex-fill">
												<span class="widget-stats-title">收录漏洞</span><span id="收录漏洞"
													class="text-primary fw-bolder fs-2">200785</span>
											</div>
										</div>
									</div>
								</div>
							</div>
							<div class="col-xl-4">
								<div class="card widget widget-stats">
									<div class="card-body">
										<div class="widget-stats-container d-flex">
											<div class="widget-stats-icon widget-stats-icon-primary">
												<i class="material-icons-outlined">format_list_bulleted</i>
											</div>
											<div class="widget-stats-content flex-fill">
												<span class="widget-stats-title">所有任务</span><span
													id="所有任务" class="text-primary fw-bolder fs-2">232</span>
											</div>
										</div>
									</div>
								</div>
							</div>
							<div class="col-xl-4">
								<div class="card widget widget-stats">
									<div class="card-body">
										<div class="widget-stats-container d-flex">
											<div class="widget-stats-icon widget-stats-icon-success">
												<i class="material-icons-outlined">check</i>
											</div>
											<div class="widget-stats-content flex-fill">
												<span class="widget-stats-title">已完成任务</span> <span
													id="已完成任务" class="text-success fw-bolder fs-2">193</span>
											</div>
										</div>
									</div>
								</div>
							</div>
							<div class="col-xl-4">
								<div class="card widget widget-stats">
									<div class="card-body">
										<div class="widget-stats-container d-flex">
											<div class="widget-stats-icon widget-stats-icon-warning">
												<i class="material-icons-outlined">card_giftcard</i>
											</div>
											<div class="widget-stats-content flex-fill">
												<span class="widget-stats-title">检测漏洞</span><span id="检测漏洞"
													class="text-warning fw-bolder fs-2">307</span>
											</div>
										</div>
									</div>
								</div>
							</div>
							<div class="col-xl-4">
								<div class="card widget widget-stats">
									<div class="card-body">
										<div class="widget-stats-container d-flex">
											<div class="widget-stats-icon widget-stats-icon-warning">
												<i class="material-icons-outlined">center_focus_weak</i>
											</div>
											<div class="widget-stats-content flex-fill">
												<span class="widget-stats-title">知识图谱节点</span><span
													id="知识图谱节点" class="text-warning fw-bolder fs-2">39402</span>
											</div>
										</div>
									</div>
								</div>
							</div>
							<div class="col-xl-12">
                                <div class="card widget widget-stats-large">
                                    <div class="row">
                                        <div class="col-xl-8">
                                            <div class="widget-stats-large-chart-container">
                                                <div class="card-header">
                                                    <h5 class="card-title">漏洞收录统计<span class="badge badge-light badge-style-light">实时</span></h5>
                                                </div>
                                                <div class="card-body">
                                                    <div id="apex-earnings"></div>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="col-xl-4">
                                            <div class="widget-stats-large-info-container">
                                                <div class="card-header">
                                                    <h5 class="card-title">最新漏洞<span class="badge badge-info badge-style-light">每周</span></h5>
                                                </div>
                                                <div class="card-body">
                                                    <p class="card-description">链接追溯于NVD、X-Force等数据库。</p>
                                                    <ul class="list-group list-group-flush">
                                                        <li class="list-group-item">CVE-2024-31104<span class="float-end text-danger"><i class="material-icons align-middle">circle</i></span></li>
                                                        <li class="list-group-item">CVE-2024-30551<span class="float-end text-danger"><i class="material-icons align-middle">circle</i></span></li>
                                                        <li class="list-group-item">CVE-2024-31115<span class="float-end text-danger"><i class="material-icons align-middle">circle</i></span></li>
                                                        <li class="list-group-item">CVE-2023-46808<span class="float-end text-success"><i class="material-icons align-middle">circle</i></span></li>
                                                        <li class="list-group-item">CVE-2024-30507<span class="float-end text-success"><i class="material-icons align-middle">circle</i></span></li>
                                                    </ul>
                                                </div>
                                            </div>
                                        </div>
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
	<script src="assets/js/parts/dashboard_1.2.js"></script>
</body>
</html>