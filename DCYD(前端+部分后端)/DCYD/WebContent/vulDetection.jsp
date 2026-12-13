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
					<a href="#"> <img src="assets/images/avatars/avatar_1.png">
						<span class="activity-indicator"></span> <span
						class="user-info-text"> <br> <span
							class="user-state-info">RISS实验室 </span>
					</span>
					</a>
				</div>
			</div>
			<div class="app-menu"></div>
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
									class="nav-link active" href="#">漏洞检测</a></li>
								<li class="nav-item"><a id="tologout" class="nav-link"
									href="LogoutS"><i class="material-icons">logout</i></a></li>
							</ul>
						</div>
					</div>
				</nav>
			</div>
			<div class="app-content">
				<div class="content-wrapper">
					<div class="row">
						<div class="col-xl-12">
							<div class="card widget widget-action-list">
								<div class="card-body">
									<div class="widget-action-list-container">
										<ul class="list-unstyled d-flex no-m">
											<li class="widget-action-list-item"><a> <span
													id="uploadedNum" class="text-primary fw-bolder fs-2"><i
														class="anticon anticon-loading"></i></span> <span
													class="widget-action-list-item-title text-muted">
														已提交 </span>
											</a></li>
											<li class="widget-action-list-item"><a> <span
													id="analyzingNum" class="text-warning fw-bolder fs-2"><i
														class="anticon anticon-loading"></i></span> <span
													class="widget-action-list-item-title text-muted">
														分析中 </span>
											</a></li>
											<li class="widget-action-list-item"><a> <span
													id="finishedNum" class="text-success fw-bolder fs-2"><i
														class="anticon anticon-loading"></i></span> <span
													class="widget-action-list-item-title text-muted">
														已完成 </span>
											</a></li>
											<li class="widget-action-list-item">
												<div class="m-t-xxl">
													<button id="codeUploadBtn" type="button"
														class="btn btn-primary btn-lg">
														<i class="material-icons">add</i>提交代码
													</button>
												</div>
											</li>
										</ul>
									</div>
								</div>
							</div>
						</div>
					</div>

					<div id="codeAnalList" class="row">
						<!-- <div class="col-xl-4">
							<div
								class="card widget widget-popular-product file-manager-recent-item">
								<div class="card-body">
									<div class="widget-popular-product-container">
										<div class="widget-popular-product-tags">
											<span class="badge badge-success badge-style-light">已完成</span>
											<span class="badge badge-style-bordered badge-primary"
												style="vertical-align: middle; float: right;">C</span>
										</div>

										<div class="widget-popular-product-content">
											<a class="widget-popular-product-title">main.c</a>
											<p class="widget-popular-product-text m-b-md">2022年12月20日
												22:20:23</p>
										</div>
										
										<button type="button" class="btn btn-primary btn-style-light nottoshow m-r-xs"><i class="anticon anticon-loading" style="margin-right: -8px;"></i></button>
										<button type="button" class="btn btn-warning btn-style-light nottoshow m-r-xs"><i class="material-icons" style="margin-right: -8px;">delete</i></button>
										
									</div>
								</div>
							</div>
						</div> -->
					</div>
				</div>
			</div>
		</div>
	</div>

	<div class="modal fade" id="codeUploadModal" tabindex="-1"
		aria-labelledby="codeUploadModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-lg modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="codeUploadModalLabel">提交代码</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<p>
						提交 C / C++ / Java / Python / JavaScript 代码，获取<strong>漏洞检测报告</strong>。
					</p>
					<p>
						<strong>请放心，代码将以加密方式传输，并暂存于无法通过网络访问的安全位置，且将于分析完成后彻底删除。</strong>
					</p>
					<!-- <div class="alert alert-info alert-style-light m-t-xxl" role="alert">
					</div> -->
					<form id="codeUploadForm" enctype="multipart/form-data"
						onsubmit="return false">
						<div class="input-group mb-3 m-t-xxl">
							<span class="input-group-text">代码别名</span> <input id="codeName"
								name="codeName" type="text" class="form-control" placeholder=""
								aria-label="" aria-describedby="basic-addon1">
						</div>


						<div class="input-group col-xl-6 m-t-lg">
							<input id="codeFileName" type="text"
								class="form-control form-control-solid-bordered"
								placeholder="选择 C / C++ / Java / Python / JavaScript 代码。"
								aria-label="选择.c/.cpp/.java/.py/js文件"
								aria-describedby="toChooseCode" disabled>
							<button class="btn btn-primary" type="button" id="toChooseCode">
								<i id="toChooseCodeIcon" class="material-icons no-m fs-5">code</i>
							</button>
						</div>

						<input type="file" class="form-control" id="codeAdd"
							name="codeAdd" placeholder="代码" style="display: none;"
							onchange="showfile_add(this)">
					</form>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-light" data-bs-dismiss="modal">取消</button>
					<button type="button" id="codeUpload" class="btn btn-primary"
						disabled>
						<i class="material-icons">check</i>提交
					</button>
				</div>
			</div>
		</div>
	</div>

	<div class="modal fade" id="codeDetailModal" tabindex="-1"
		aria-labelledby="codeDetailModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-xl modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="codeDetailName"></h5>
															
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<!-- <a id="toDetectReport" href="#"
						class="btn btn-primary btn-style-light m-t-lg"><i
						class="material-icons">data_array</i>获取漏洞检测报告</a> -->
					<div>

						<div class="row">
							<div class="col-xl-4">
								<div class="card widget widget-list">
									<div class="card-header">
										<h5 class="card-title">检测概览
										<span id="" class="badge badge-style-bordered badge-light text-dark"></span>
												</h5>
									</div>
									<div class="card-body">
											<span id="vulAddTime" class="text-muted m-b-xs d-block">
										</span>
										<span id="vulTotalNum" class="text-muted m-b-xs d-block">共识别出  个可能存在的漏洞
										</span>
										<ul id="vulGeneralList" class="widget-list-content list-unstyled">

											<li class="noVulDeteced widget-list-item widget-list-item-green"><span
												class="widget-list-item-icon"> <i
													class="material-icons-outlined">task_alt</i>
											</span> <span class="widget-list-item-description"> <a
													href="#" class="widget-list-item-description-title"></a> <span
													class="widget-list-item-description-date"></span>
											</span> <span class="widget-list-item-transaction-amount-positive">暂未检测出漏洞</span>
											</li>

											<li class="vulGeneralList widget-list-item widget-list-item-green"><span
												class="widget-list-item-icon"> <i
													class="material-icons-outlined">warning</i>
											</span> <span class="widget-list-item-description"> <a
													href="#" class="widget-list-item-description-title">
														堆缓冲区溢出 </a> <span class="widget-list-item-description-date">
														第 22 行 </span>
											</span> <span class="widget-list-item-transaction-amount-positive">低风险</span>
											</li>
											<li class="vulGeneralList widget-list-item widget-list-item-blue"><span
												class="widget-list-item-icon"> <i
													class="material-icons-outlined">warning</i>
											</span> <span class="widget-list-item-description"> <a
													href="#" class="widget-list-item-description-title">
														栈缓冲区溢出 </a> <span class="widget-list-item-description-date">
														第 37 行 </span>
											</span> <span class="widget-list-item-transaction-amount-primary">未知风险</span>
											</li>
											<li class="vulGeneralList widget-list-item widget-list-item-yellow"><span
												class="widget-list-item-icon"> <i
													class="material-icons-outlined">warning</i>
											</span> <span class="widget-list-item-description"> <a
													href="#" class="widget-list-item-description-title">
														写入-何处-条件 </a> <span class="widget-list-item-description-date">
														第 50 行 </span>
											</span> <span class="widget-list-item-transaction-amount-warning">中风险</span>
											</li>
											<li class="vulGeneralList widget-list-item widget-list-item-red"><span
												class="widget-list-item-icon"> <i
													class="material-icons-outlined">warning</i>
											</span> <span class="widget-list-item-description"> <a
													href="#" class="widget-list-item-description-title">
														昕业专属错误 </a> <span class="widget-list-item-description-date">
														第 22 行 </span>
											</span> <span class="widget-list-item-transaction-amount-negative">高风险</span>
											</li>
										</ul>
									</div>
								</div>
							</div>
							<div class="col-xl-8" id="vulDetailList">
								<div class="card widget widget-list">
									<div class="card-header">
										<h5 class="card-title">
											堆缓冲区溢出<span class="badge badge-style-bordered badge-dark">第
												22 行</span>
										</h5>
									</div>
									<div class="card-body">
										<span class="badge badge-style-bordered badge-primary">CWE-123</span>
										<span class="badge badge-style-bordered badge-success">低风险</span>


										<div class="row m-t-sm">
											<span class="text-muted m-b-xs d-block">可能导致栈缓冲区溢出或越界访问</span>
											<span class="widget-popular-blog-text">
												在第37行的memmove()调用中，使用sizeof(structCharVoid.charFirst)来计算拷贝数据的长度，但这可能导致栈缓冲区溢出，因为sizeof(structCharVoid.charFirst)可能大于源数据的长度。
											</span>
										</div>
									</div>
								</div>

							</div>
						</div>
					</div>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-light" data-bs-dismiss="modal">关闭</button>
				</div>
			</div>
		</div>
	</div>

	<div class="modal fade" id="deleteCodeConfirmModal" tabindex="-1"
		aria-labelledby="deleteCodeConfirmModalLabel" aria-hidden="true">
		<div class="modal-dialog">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="deleteCodeConfirmModalLabel"></h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<div class="alert alert-warning alert-style-light" role="alert">
						所选代码分析将被删除。</div>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-light" data-bs-dismiss="modal">取消</button>
					<button type="button" id="toDeleteCodeBtn" class="btn btn-warning">
						<i class="material-icons">delete</i>删除
					</button>
				</div>
			</div>
		</div>
	</div>

	<div class="notification-toast top-right" id="notification-toast"></div>

	<!-- Javascripts -->
	<script src="assets/plugins/jquery/jquery-3.5.1.min.js"></script>
	<script src="assets/plugins/jquery/jquery.cookie.min.js"></script>
	<script src="assets/plugins/bootstrap/js/popper.min.js"></script>
	<script src="assets/plugins/bootstrap/js/bootstrap.min.js"></script>
	<script src="assets/plugins/perfectscroll/perfect-scrollbar.min.js"></script>
	<script src="assets/plugins/pace/pace.min.js"></script>
	<script src="assets/plugins/lightbox/fslightbox-3.3.1.js"></script>
	<script src="assets/js/main.min.js"></script>
	<script src="assets/js/custom.js"></script>
	<script src="assets/js/parts/generalMenu.js"></script>
	<script src="assets/js/parts/vulDetection.js"></script>


	<script src="assets/vendors/datatables/jquery.dataTables.min.js"></script>
	<script src="assets/vendors/datatables/dataTables.bootstrap.min.js"></script>
	<script src="assets/vendors/datatables/dataTables.buttons.min.js"></script>
	<script src="assets/vendors/datatables/buttons.html5.min.js"></script>
	<script src="assets/vendors/datatables/jszip.min.js"></script>
	<script src="assets/vendors/datatables/buttons.colVis.min.js"></script>
	<script src="assets/vendors/datatables/dataTables.select.min.js"></script>
	<script src="assets/plugins/select2/js/select2.full.min.js"></script>
	<script src="assets/plugins/flatpickr/flatpickr.js"></script>
	<script src="assets/plugins/flatpickr/flatpickr-zh.js"></script>
</body>
</html>