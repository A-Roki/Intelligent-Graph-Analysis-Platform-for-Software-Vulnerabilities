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
<link href="assets/vendors/datatables/dataTables.bootstrap.min.css"
	rel="stylesheet">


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
							<div class="col-xl-12">
								<div class="card">
									<div class="card-body">
										<div>
											<a href="#" id="exportbtn"
												class="btn btn-primary btn-style-light float-end"><i
												class="material-icons">file_download</i>导出</a>
										</div>
										<table id="data-table" class="table table-striped table-responsive" style="width:100%;">
											<thead>
												<tr>
													<th>CVE编号</th>
													<th>CWE编号</th>
													<th>攻击复杂性</th>
													<th>保密性影响</th>
													<th>完整性影响</th>
													<th>严重性评分</th>
													<th>最近更新日期</th>
													<th>分类</th>
													<th>语言</th>
													<th>项目</th>
													<th></th>
												</tr>
											</thead>
										</table>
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
	<script src="assets/js/parts/datasets.js"></script>
	
	
	<script src="assets/vendors/datatables/jquery.dataTables.min.js"></script>
	<script src="assets/vendors/datatables/dataTables.bootstrap.min.js"></script>
	<script src="assets/vendors/datatables/dataTables.buttons.min.js"></script>
	<script src="assets/vendors/datatables/buttons.html5.min.js"></script>
	<script src="assets/vendors/datatables/jszip.min.js"></script>
	<script src="assets/vendors/datatables/buttons.colVis.min.js"></script>
	<script src="assets/vendors/datatables/dataTables.select.min.js"></script>
</body>
</html>