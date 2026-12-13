/**
 * 
 */
var targetBtn, reportTable, $buttons;

$("#detection-li").addClass("active-page");
$("#detection-a").addClass("active");

$(function() {
	$(document).on("click", "#codeUploadBtn", function() {
		$("#codeName").val('');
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
		if (suffix == ".cpp" || suffix == ".c" || suffix == ".java" || suffix == ".py" || suffix == ".js") {
			$("#codeFileName").val(filename);
			$("#codeUpload").attr("disabled", false);
		}
		else if (filesize / (1024 * 1024) > 0.03) {
			tonotification2("提示", "非常抱歉，文件大小限制在30KB以内。如需大量代码检测，请联络RISS实验室。");
			document.getElementById('codeAdd').value = '';
			$("#codeFileName").val('');
			$("#codeUpload").attr("disabled", true);
		}
		else {
			tonotification2("提示", "请选择.c/.cpp/.java/.py/.js格式代码文件。");
			document.getElementById('codeAdd').value = '';
			$("#codeFileName").val('');
			$("#codeUpload").attr("disabled", true);
		}
	}
}

$(function() {
	$(document).on("click", "#codeUpload", function() {
		if ($("#codeName").val() == '') {
			tonotification2("提示", "请输入代码别名。");
		}
		else if ($("#codeName").val().trim().length > 20) {
			tonotification2("提示", "请调整代码别名，代码别名限20字以内。");
		}
		else if (document.getElementById('codeAdd').value == "") {
			tonotification2("提示", "请选择 C / C++ / Java / Python / JavaScript 代码。");
		}
		else {

			var clickedBtn = $(this);
			clickedBtn.attr("disabled", true);
			clickedBtn.text("");
			clickedBtn.append(`<i class="anticon anticon-loading" style="margin-left:6px !important;"></i>`);

			$.ajax({
				url: "CodeVulDetectionS",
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
						$("#uploadedNum").html(Number($("#uploadedNum").html()) + 1);
						$("#analyzingNum").html(Number($("#analyzingNum").html()) + 1);
						LoadAllCodeList();
						tonotification2("提示", "代码已提交，正在检测中。");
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
			url: "LoadACodeVulDetectS",
			type: "post",
			data: {
				"codeID": targetCodeID
			},
			dataType: "json",
			error: function() {
				tonotification2("错误", errorNotification);
				clickedBtn.attr("disabled", false);
			},
			success: function(data) {
				console.log(data);
				clickedBtn.attr("disabled", false);
				if (data.ResultCode != "SUCCESS") {
					tonotification2("错误", dataErrorNotification);
				}
				else {
					$(".vulGeneralList").hide();
					$(".vulGeneralList").empty();
					$("#vulDetailList").empty();
					$("#vulAddTime").text("");
					$("#vulTotalNum").text("当前检测报告已过期，请重新检测。");
					$("#codeDetailName").html(data.codeInfo.codeName + " - 漏洞检测报告");
					$("#codeDetailModal").modal("show");
					//$("#toDetectReport").attr("href", data.codeInfo.finalSrc);
					//$("#toDetectReport").attr("download", data.codeInfo.codeName + " 漏洞检测报告");

					var 漏洞数量 = 0;
					$("#vulAddTime").text("提交于 "+data.codeInfo.addTime +" 的代码");
					if (data.codeInfo.result.result == 1) {
						$(".noVulDeteced").hide();
						漏洞数量 = data.codeInfo.result.vuls.length;

						for (var i = 0; i < 漏洞数量; i++) {
							var thisVul = data.codeInfo.result.vuls[i];
							var addHTMLGeneral, addHTMLDetail, CWEWeb;

							var 漏洞级别 = `未知风险`;
							var 图标颜色 = `blue`;
							var 漏洞颜色 = `primary`;
							var 级别颜色=  `primary`;

							if (isNumber(thisVul.cvss)) {
								if (thisVul.cvss >= 7) {
									漏洞级别 = `高风险`;
									图标颜色 = `red`;
									漏洞颜色 = `negative`;
									级别颜色=  `danger`;
								}
								else if (thisVul.cvss >= 4) {
									漏洞级别 = `中风险`;
									图标颜色 = `yellow`;
									漏洞颜色 = `warning`;
									级别颜色=  `warning`;
								}
								else {
									漏洞级别 = `低风险`;
									图标颜色 = `green`;
									漏洞颜色 = `positive`;
									级别颜色 = `success`;
								}
							}
							
							CWEWeb = "https://cwe.mitre.org/data/definitions/" + thisVul.type.match(/\d+/g)+".html";
			
							addHTMLGeneral = `<li class="widget-list-item widget-list-item-` + 图标颜色 + ` vulGeneralList"><span
												class="widget-list-item-icon"> <i
													class="material-icons-outlined">warning</i>
											</span> <span class="widget-list-item-description"> <a
													href="javascript:void(0);" class="widget-list-item-description-title">
														`+ thisVul.commonMsg + ` </a> <span class="widget-list-item-description-date">
														第 `+ thisVul.line + ` 行 </span>
											</span> <span class="widget-list-item-transaction-amount-`+ 漏洞颜色 + `">` + 漏洞级别 + `</span>
											</li>`;
							addHTMLDetail = `<div class="card widget widget-list vulDetail m-b-lg">
									<div class="card-header">
										<h5 class="card-title">`+ thisVul.commonMsg + `<span class="badge badge-style-bordered badge-dark">第
												`+ thisVul.line + ` 行</span>
										</h5>
									</div>
									<div class="card-body">
										<span class="badge badge-style-bordered badge-primary">`+ thisVul.type + `</span>
										<span class="badge badge-style-bordered badge-`+级别颜色+`">`+漏洞级别+`</span>


										<div class="row m-t-sm">
											<span class="text-muted m-b-xs d-block">`+ thisVul.consequence + `</span>
											<span class="widget-popular-blog-text">
												`+ thisVul.detailMsg + `
											</span>
										</div>
										
										<a style="float:right;" title="进一步查看CWE描述" target=“_blank” href="`+CWEWeb+`" class="btn btn-light btn-rounded m-t-xs"><i class="material-icons no-m">arrow_right_alt</i></a>
									</div>
								</div>`;


							$("#vulGeneralList").append(addHTMLGeneral);
							$("#vulDetailList").append(addHTMLDetail);
						}

					}
					else {
						$(".noVulDeteced").show();
					}


					$("#vulTotalNum").text("共识别出 " + 漏洞数量 + " 个可能存在的漏洞");

				}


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
			url: "DeleteCodeVulDetectS",
			type: "post",
			data: {
				"codeID": targetBtn.attr("codeID")
			},
			dataType: "json",
			error: function() {
				tonotification2("错误", errorNotification);
				clickedBtn.attr("disabled", false);
			},
			success: function(data) {
				clickedBtn.attr("disabled", false);
				if (data.ResultCode != "SUCCESS") {
					tonotification2("错误", dataErrorNotification);
				}
				else {
					$("#deleteCodeConfirmModal").modal("hide");
					targetBtn.parent().parent().parent().parent().hide();
					tonotification2("提示", "所选漏洞检测已删除。");
				}
			}
		});
	})
});

function LoadAllCodeList() {
	$("#codeAnalList").empty();
	$.ajax({
		url: "LoadAllCodeVulDetectS",
		type: "post",
		dataType: "json",
		error: function() {
			tonotification2("错误", errorNotification);
		},
		success: function(data) {
			var uploadedNum = data.Codes.length, analyzingNum = 0, finishedNum = 0;

			for (var i = 0; i < data.Codes.length; i++) {
				var state, disabled = "", detailsBtnI = `<i class="material-icons" style="margin-right: -8px;">find_in_page</i>`;
				var refresh = "";
				if (data.Codes[i].state == 1) {
					finishedNum++;
					state = `<span class="badge badge-success badge-style-light">已完成</span>`;
				}
				else if (data.Codes[i].state == 0 || data.Codes[i].state == 2) {
					analyzingNum++;
					state = `<span class="badge badge-warning badge-style-light">检测中</span>`;
					disabled = "disabled";
					detailsBtnI = `<i class="anticon anticon-loading" style="margin-right: -8px;"></i>`;
					refresh = `<a href="javascript:void(0);" class="m-r-xxs refreshCode" style="vertical-align: middle; float: right;"> <i class="material-icons">refresh</i></a>`;
				}
				else {
					var errorRemind = "未知错误";
					if (data.Codes[i].state == 4) {
						errorRemind = "检测超时";
					}
					else if (data.Codes[i].state == 5) {
						errorRemind = "代码长度超限，请联络RISS实验室检测";
					}
					state = `<button class="badge btn-danger btn-style-light badge-danger badge-style-light" data-bs-container="body" data-bs-toggle="popover" data-bs-trigger="focus" data-bs-placement="top" data-bs-content="` + errorRemind + `" data-bs-original-title="" title="">检测失败</button>`;
					disabled = "disabled";
				}

				var addHTML = `<div class="col-xl-4">
							<div
								class="card widget widget-popular-product file-manager-recent-item">
								<div class="card-body">
									<div class="widget-popular-product-container">
										<div class="widget-popular-product-tags">
											`+ state + `
											<span class="badge badge-style-bordered badge-primary"
												style="vertical-align: middle; float: right;">`+ data.Codes[i].fileSuffix + `</span>
											`+ refresh + `
										</div>

										<div class="widget-popular-product-content">
											<a class="widget-popular-product-title">`+ data.Codes[i].codeName + `</a>
											<p class="widget-popular-product-text m-b-md">`+ data.Codes[i].addTime + `</p>
										</div>
										
										<button type="button" codeID = '`+ data.Codes[i].codeID + `' class="btn btn-primary btn-style-light nottoshow m-r-xs showCode"` + disabled + `>` + detailsBtnI + `</button>
										<button type="button" codeID = '`+ data.Codes[i].codeID + `' class="btn btn-warning btn-style-light nottoshow m-r-xs deleteCode"` + disabled + `><i class="material-icons" style="margin-right: -8px;">delete</i></button>
										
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

$('#exportBtn').on('click', function() {
	var btnClass = ".buttons-excel";
	if (btnClass)
		$buttons.find(btnClass).click();
});


function isNumber(value) {
	return !isNaN(parseFloat(value)) && isFinite(value);
}
