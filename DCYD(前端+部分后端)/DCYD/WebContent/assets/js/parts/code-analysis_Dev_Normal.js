/**
 * 
 */
var targetBtn;
var targetExample = 1;

$("#code-analysis-li").addClass("active-page");
$("#code-analysis-a").addClass("active");

$(function() {
	$(document).on("click", "#toShowExampleAST", function() {
		$("#toShowExampleASTCheckICON").hide();
		$("#toShowExampleASTRightICON").hide();
		$("#toShowExampleASTLoading").show()
		
		setTimeout(() => {
		$("#exampleAST"+targetExample).show();
		$("#toShowExampleASTLoading").hide();
		$("#toShowExampleASTCheckICON").show();
		
		}, 1200);

		//$("#codeDetailExampleModal1").modal('show');
	})
});

$(function() {
	$(document).on("click", "#toExample1", function() {
		$("#toShowExampleASTCheckICON").hide();
		$("#toShowExampleASTLoading").hide();
		$("#toShowExampleASTRightICON").show();
		$(".exampleCode").hide();
		$("#exampleCode1").show();
		$(".exampleAST").hide();
		targetExample = 1;
		//$("#codeDetailExampleModal1").modal('show');
	})
});

$(function() {
	$(document).on("click", "#toExample2", function() {
		$("#toShowExampleASTCheckICON").hide();
		$("#toShowExampleASTLoading").hide();
		$("#toShowExampleASTRightICON").show();
		$(".exampleCode").hide();
		$("#exampleCode2").show();
		$(".exampleAST").hide();
		targetExample = 2;
		//$("#codeDetailExampleModal2").modal('show');
	})
});

$(function() {
	$(document).on("click", "#toExample3", function() {
		$("#toShowExampleASTCheckICON").hide();
		$("#toShowExampleASTLoading").hide();
		$("#toShowExampleASTRightICON").show();
		$(".exampleCode").hide();
		$("#exampleCode3").show();
		$(".exampleAST").hide();
		targetExample = 3;
		//$("#codeDetailExampleModal3").modal('show');
	})
});
$(function() {
	$(document).on("click", "#codeUploadBtn", function() {
		$("#codeFileName").val('');
		$("#codeUpload").attr("disabled", true);
		$("#codeUploadModal").modal('show');
	})
});

$(function() {
	$(document).on("click", "#toChooseCode", function() {
		$("#codeAdd").click();
	})
});

$(function() {
	$(document).on("click", "#codeFileName", function() {
		$("#codeAdd").click();
	})
});

$(function() {
	$(document).on("click", ".refreshCode", function() {
		LoadAllCodeList();
	})
});


$(document)
	.ready(
			function() {
			LoadAllCodeList();
			hljs.highlightAll();
			});

function showfile_add(file) {
	if (document.getElementById('codeAdd').value == "") {
		$("#codeFileName").val('');
		$("#codeUpload").attr("disabled", true);
	}
	else {
		var filename = file.files[0].name;
		var filesize = file.files[0].size;
		var suffix = filename.substr(filename.lastIndexOf('.')).toLowerCase();
		if (suffix == ".cpp" || suffix == ".c") {
			$("#codeFileName").val(filename);
			$("#codeUpload").attr("disabled", false);
		}
		else if (filesize / (1024 * 1024) > 50) {
			tonotification2("提示", "非常抱歉，文件大小限制在50MB以内。如需大量代码分析，请联络RISS实验室。");
			document.getElementById('codeAdd').value = '';
			$("#codeFileName").val('');
			$("#codeUpload").attr("disabled", true);
		}
		else {
			tonotification2("提示", "请选择.C或.CPP格式代码文件。");
			document.getElementById('codeAdd').value = '';
			$("#codeFileName").val('');
			$("#codeUpload").attr("disabled", true);
		}
	}
}

$(function() {
	$(document).on("click", "#codeUpload", function() {
		if($("#codeName").val() == '')
		{
			tonotification2("提示", "请输入代码别名。");
		}
		else if($("#codeName").val().trim().length > 20)
		{
			tonotification2("提示", "请调整代码别名，代码别名限20字以内。");
		}
		else if (document.getElementById('codeAdd').value == "") {
			tonotification2("提示", "请选择 C / C++ 代码。");
		}
		else {
			
			var clickedBtn = $(this);
			clickedBtn.attr("disabled", true);
			clickedBtn.text("");
			clickedBtn.append(`<i class="anticon anticon-loading" style="margin-left:6px !important;"></i>`);
			
			$.ajax({
				url: "CodeAnalS",
				type: "post",
				data: new FormData(
					$('#codeUploadForm')[0]),
				cache: false,
				processData: false,
				contentType: false,
				dataType: "json",
				error: function() {
					tonotification2("错误", errorNotification);
					clickedBtn.attr("disabled", false);
					clickedBtn.empty();
					clickedBtn.append(`<i class="material-icons">check</i>提交`);
				},
				success: function(data) {
					console.log(data);
					clickedBtn.attr("disabled", false);
					clickedBtn.empty();
					clickedBtn.append(`<i class="material-icons">check</i>提交`);

					if (data.ResultCode != "SUCCESS") {
						tonotification2("错误", dataErrorNotification);
					}
					else {
						$("#uploadedNum").html(Number($("#uploadedNum").html())+1);
						$("#analyzingNum").html(Number($("#analyzingNum").html())+1);
						LoadAllCodeList();
						tonotification2("提示", "代码已提交，正在分析中。");
						$("#codeUploadModal").modal('hide');
					}

				}
			});
		}
	})
});

$(function() {
	$(document).on("click", ".showCode", function() {
		
		var targetCodeID = $(this).attr("codeID");
		
			var clickedBtn = $(this);
			clickedBtn.attr("disabled", true);
			
			$.ajax({
				url: "LoadACodeAnalS",
				type: "post",
				data:{
					"codeID" : targetCodeID
				},
				dataType: "json",
				error: function() {
					tonotification2("错误", errorNotification);
					clickedBtn.attr("disabled", false);
				},
				success: function(data) {
					clickedBtn.attr("disabled", false);
					if(data.ResultCode !="SUCCESS")
					{
						tonotification2("错误", dataErrorNotification);
					}
					else
					{
						$("#codeDetailName").html(data.codeInfo.codeName);
						$("#codeDetailModal").modal("show");
						$("#CPGImage").attr("src",data.codeInfo.finalSrc);
						$("#CPGImageLightBox").attr("href",data.codeInfo.finalSrc);
						$("#toCPGImag").attr("href",data.codeInfo.finalSrc);
						$("#toCPGJSON").attr("href",data.codeInfo.cpgJsonSrc);
						$("#toFunc").attr("href",data.codeInfo.funcNameSrc);
						$("#toCPGImag").attr("download",data.codeInfo.codeName + " 代码属性图");
						$("#toCPGJSON").attr("download",data.codeInfo.codeName + " 代码属性图JSON描述");
						$("#toFunc").attr("download",data.codeInfo.codeName + " 代码函数概览");
						
						refreshFsLightbox();
					}
					console.log(data);
					
				}
			});
	})
});

$(function() {
	$(document).on("click", ".deleteCode", function() {
		
		targetBtn = $(this);
		$("#deleteCodeConfirmModal").modal("show");
	})
});

$(function() {
	$(document).on("click", "#toDeleteCodeBtn", function() {
				
			var clickedBtn = $(this);
			clickedBtn.attr("disabled", true);
			
			$.ajax({
				url: "DeleteCodeAnalS",
				type: "post",
				data:{
					"codeID" : targetBtn.attr("codeID")
				},
				dataType: "json",
				error: function() {
					tonotification2("错误", errorNotification);
					clickedBtn.attr("disabled", false);
				},
				success: function(data) {
					clickedBtn.attr("disabled", false);
					if(data.ResultCode !="SUCCESS")
					{
						tonotification2("错误", dataErrorNotification);
					}
					else
					{
						$("#deleteCodeConfirmModal").modal("hide");		
						targetBtn.parent().parent().parent().parent().hide();
						tonotification2("提示", "所选代码分析已删除。");			
					}
				}
			});
	})
});

function LoadAllCodeList()
{
	
				$("#codeAnalList").empty();
				$.ajax({
				url: "LoadAllCodeAnalS",
				type: "post",
				dataType: "json",
				error: function() {
					tonotification2("错误", errorNotification);
				},
				success: function(data) {
					var uploadedNum = data.Codes.length, analyzingNum = 0, finishedNum = 0;
					
					for(var i=0; i<data.Codes.length; i++)
					{
						var state, disabled="", detailsBtnI=`<i class="material-icons" style="margin-right: -8px;">find_in_page</i>`;
						var refresh="";
						if(data.Codes[i].state == 1)
						{
							finishedNum++;
							state = `<span class="badge badge-success badge-style-light">已完成</span>`;
						}
						else if(data.Codes[i].state == 0)
						{
							analyzingNum++;
							state = `<span class="badge badge-warning badge-style-light">分析中</span>`;
							disabled = "disabled";
							detailsBtnI=`<i class="anticon anticon-loading" style="margin-right: -8px;"></i>`;
							refresh = `<a href="javascript:void(0);" class="m-r-xxs refreshCode" style="vertical-align: middle; float: right;"> <i class="material-icons">refresh</i></a>`;
						}
						else
						{
							state = `<button class="badge btn-danger btn-style-light badge-danger badge-style-light" data-bs-container="body" data-bs-toggle="popover" data-bs-trigger="focus" data-bs-placement="top" data-bs-content="`+data.Codes[i].result.errorShow+`" data-bs-original-title="" title="">分析失败</button>`;
							disabled = "disabled";
						}
						
						var addHTML = `<div class="col-xl-4">
							<div
								class="card widget widget-popular-product file-manager-recent-item">
								<div class="card-body">
									<div class="widget-popular-product-container">
										<div class="widget-popular-product-tags">
											`+state+`
											<span class="badge badge-style-bordered badge-primary"
												style="vertical-align: middle; float: right;">`+data.Codes[i].fileSuffix+`</span>
											`+refresh+`
										</div>

										<div class="widget-popular-product-content">
											<a class="widget-popular-product-title">`+data.Codes[i].codeName+`</a>
											<p class="widget-popular-product-text m-b-md">`+data.Codes[i].addTime+`</p>
										</div>
										
										<button type="button" codeID = '`+data.Codes[i].codeID+`' class="btn btn-primary btn-style-light nottoshow m-r-xs showCode"`+disabled+`>`+detailsBtnI+`</button>
										<button type="button" codeID = '`+data.Codes[i].codeID+`' class="btn btn-warning btn-style-light nottoshow m-r-xs deleteCode"`+disabled+`><i class="material-icons" style="margin-right: -8px;">delete</i></button>
										
									</div>
								</div>
							</div>
						</div>`;
						
						$("#codeAnalList").append(addHTML);
					}
					$("#uploadedNum").html(uploadedNum);
					$("#analyzingNum").html(analyzingNum);
					$("#finishedNum").html(finishedNum);
					$('[data-bs-toggle="popover"]').popover();
				}
			});
}