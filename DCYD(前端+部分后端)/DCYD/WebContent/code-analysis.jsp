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
<link href="assets/plugins/highlight/styles/github-gist.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/highlight.js/11.8.0/styles/default.min.css">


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
									class="nav-link active" href="#">代码分析</a></li>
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

					<div class="row">
						<div class="col-xl-12">
							<div class="card">
								<div class="card-body">
									<div class="row">

										<div class="col-xl-4">

											<div class="example-container">
												<div class="example-content" style="height:400px;">
													<pre id="exampleCode1" class="exampleCode">
        <code class="language-cpp" style="background: transparent;">
void foo ()
{
  int x = source ();
  if(х < MAX)
  {
    int y = 2 * x;
    sink (y) ;
  }
}          
        </code>
    </pre>
    <pre id="exampleCode2" class="exampleCode" style="display:none;">
        <code class="language-cpp" style="background: transparent;">
int main() 
{
  int score;
  printf("请输入考试成绩：");
  scanf("%d", &score);
  if (score >= 60)
  {
    printf("及格！\n");
  } 
  else
  {
    printf("不及格！\n");
  }
  return 0;
}
        </code>
    </pre>
    <pre id="exampleCode3" class="exampleCode" style="display:none;">
        <code class="language-cpp" style="background: transparent;">
int main() 
{
  int num = 10;
  printf("请输入一个整数：");
  scanf("%d", &num);
  printf("您输入的整数是：%d\n", num);
  return 0;
}

        </code>
    </pre>
												</div>
											</div>
										</div>
										<div class="col-xl-1" style="display:flex;justify-content:center;align-items:center;">
											<button id="toShowExampleAST" type="button" class="btn btn-primary btn-burger btn-style-light" style="display:flex;justify-content:center;align-items:center;"><i id="toShowExampleASTCheckICON" class="material-icons" style="display:none;">check</i><i id="toShowExampleASTRightICON" class="material-icons">keyboard_double_arrow_right</i><div id="toShowExampleASTLoading" class="spinner-border" role="status" style="display:none;">
    <span class="visually-hidden">Loading...</span>
</div>	</button>
										
										</div>
										<div class="col-xl-7">
											<div class="card">
												<a data-fslightbox="gallery" class="exampleAST" id="exampleAST1" style="display:none; max-height:400px;"
													href="https://rissplat.dingdang.tech/AnalDataBunch/picture/1.svg">
													<img
													src="https://rissplat.dingdang.tech/AnalDataBunch/picture/1.svg"
													class="card-img-top" alt="CPG" style="max-height:400px;">
												</a>
												<a data-fslightbox="gallery" class="exampleAST" id="exampleAST2" style="display:none;"
													href="https://rissplat.dingdang.tech/AnalDataBunch/picture/2.svg">
													<img
													src="https://rissplat.dingdang.tech/AnalDataBunch/picture/2.svg"
													class="card-img-top" alt="CPG" style="max-height:400px;">
												</a>
												<a data-fslightbox="gallery" class="exampleAST" id="exampleAST3" style="display:none;"
													href="https://rissplat.dingdang.tech/AnalDataBunch/picture/3.svg">
													<img
													src="https://rissplat.dingdang.tech/AnalDataBunch/picture/3.svg"
													class="card-img-top" alt="CPG" style="max-height:400px;">
												</a>
											</div>
										</div>

									</div>
									<div class="row m-t-lg">
										<div class="d-flex">
											<a href="javascript:void(0)" id="toExample1"
												class="btn btn-primary btn-style-light flex-grow-1 m-l-xxs"><i
												class="material-icons">code</i>示例1</a> <a
												href="javascript:void(0)" id="toExample2"
												class="btn btn-primary btn-style-light flex-grow-1 m-l-xxs"><i
												class="material-icons">code</i>示例2</a> <a
												href="javascript:void(0)" id="toExample3"
												class="btn btn-primary btn-style-light flex-grow-1 m-l-xxs"><i
												class="material-icons">code</i>示例3</a>

										</div>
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
						提交 C / C++ 代码，获取<strong>代码属性图</strong>（含图片和JSON描述）以及<strong>函数概览</strong>。
					</p>
					<p>
						代码属性图的JSON描述将用于后续<strong>漏洞检测</strong>和<strong>漏洞诊断</strong>。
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
								placeholder="选择 C / C++ 代码" aria-label="选择.c/.cpp文件"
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

	<div class="modal fade" id="codeDetailExampleModal1" tabindex="-1"
		aria-labelledby="codeDetailExampleModal1Label" aria-hidden="true">
		<div class="modal-dialog modal-lg modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="codeDetailExampleModal1Label">分析详情</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<div class="row">

						<div class="col-xl-4">

							<div class="example-container">
								<div class="example-content">
									<code>void foo ()</code>
									<br> {<br> &nbsp;&nbsp;int x = source ();<br>
									&nbsp;&nbsp;if(х < MAX)<br> &nbsp;&nbsp;{<br>
									&nbsp;&nbsp;&nbsp;&nbsp;int y = 2 * x;<br>
									&nbsp;&nbsp;&nbsp;&nbsp;sink (y) ;<br> &nbsp;&nbsp;}<br>
									} <br>
								</div>
							</div>
						</div>
						<div class="col-xl-8">
							<div class="card">
								<a data-fslightbox="gallery"
									href="https://rissplat.dingdang.tech/AnalDataBunch/picture/1.svg">
									<img
									src="https://rissplat.dingdang.tech/AnalDataBunch/picture/1.svg"
									class="card-img-top" alt="CPG">
								</a>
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

	<div class="modal fade" id="codeDetailExampleModal2" tabindex="-1"
		aria-labelledby="codeDetailExampleModal1Label" aria-hidden="true">
		<div class="modal-dialog modal-lg modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="codeDetailExampleModal2Label">分析详情</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<div class="row">

						<div class="col-xl-4">
							<div class="example-container">
								<div class="example-content">
									<code>int main()</code>
									<br> {<br> &nbsp;&nbsp;int score;<br>&nbsp;&nbsp;printf("请输入考试成绩：");<br>
									&nbsp;&nbsp;scanf("%d", &score);<br> &nbsp;&nbsp;if (score
									>= 60) {<br> &nbsp;&nbsp;&nbsp;&nbsp; printf("及格！\n");<br>
									&nbsp;&nbsp;} else {<br> &nbsp;&nbsp;&nbsp;&nbsp;
									printf("不及格！\n");<br> &nbsp;&nbsp; }<br>
									&nbsp;&nbsp;return 0;<br> } <br>
								</div>
							</div>
						</div>
						<div class="col-xl-8">
							<div class="card">
								<a data-fslightbox="gallery"
									href="https://rissplat.dingdang.tech/AnalDataBunch/picture/2.svg">
									<img
									src="https://rissplat.dingdang.tech/AnalDataBunch/picture/2.svg"
									class="card-img-top" alt="CPG">
								</a>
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

	<div class="modal fade" id="codeDetailExampleModal3" tabindex="-1"
		aria-labelledby="codeDetailExampleModal1Label" aria-hidden="true">
		<div class="modal-dialog modal-lg modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="codeDetailExampleModal3Label">分析详情</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<div class="row">

						<div class="col-xl-4">
							<div class="example-container">
								<div class="example-content">
									<code>int main()</code>
									<br> {<br> &nbsp;&nbsp;int num = 10;<br>
									&nbsp;&nbsp;printf("请输入一个整数：");<br>
									&nbsp;&nbsp;scanf("%d", &num);<br>
									&nbsp;&nbsp;printf("您输入的整数是：%d\n", num);<br>
									&nbsp;&nbsp;return 0;<br> } <br>
								</div>
							</div>
						</div>
						<div class="col-xl-8">
							<div class="card">
								<a data-fslightbox="gallery"
									href="https://rissplat.dingdang.tech/AnalDataBunch/picture/3.svg">
									<img
									src="https://rissplat.dingdang.tech/AnalDataBunch/picture/3.svg"
									class="card-img-top" alt="CPG">
								</a>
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

	<div class="modal fade" id="codeDetailModal" tabindex="-1"
		aria-labelledby="codeDetailModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-lg modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="codeDetailName">代码详情</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<div class="card">
						<a id="CPGImageLightBox" data-fslightbox="gallery"
							href="assets/images/avatars/avatar.png"> <img id="CPGImage"
							class="card-img-top" alt="CPG">
						</a>
					</div>
					<a id="toCPGImag" href="#"
						class="btn btn-primary btn-style-light m-t-lg"><i
						class="material-icons">hub</i>获取代码属性图</a> <a id="toCPGJSON" href="#"
						class="btn btn-primary btn-style-light m-t-lg"><i
						class="material-icons">data_array</i>获取代码属性图JSON描述</a> <a id="toFunc"
						href="#" class="btn btn-primary btn-style-light m-t-lg"><i
						class="material-icons">functions</i>获取代码函数概览</a>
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
	<script src="assets/js/parts/code-analysis_1.3.js"></script>
	<script
		src="https://cdnjs.cloudflare.com/ajax/libs/highlight.js/11.8.0/highlight.min.js"></script>
</body>
</html>