/**
 * 
 */
var targetBtn, reportTable, $buttons;

$("#detection-li").addClass("active-page");
$("#detection-a").addClass("active");

$(function() {
	$(document).on("click", "#toExample1", function() {
		$("#codeDetailName").html("示例1 - 漏洞检测报告");

		if (reportTable != null) {
			reportTable.destroy();
		}
		var addHTML = `<tr>
							<td>demo1_1.c</td>
							<td>DemoFunc1_1</td>
							<td>Line5</td>
							<td>CWE119</td>
							</tr>
							<tr>
							<td>demo1_2.c</td>
							<td>DemoFunc1_2</td>
							<td>Line6</td>
							<td>CWE120</td>
							</tr>
							<tr>
							<td>demo1_3.c</td>
							<td>DemoFunc1_3</td>
							<td>Line4</td>
							<td>CWE119</td>
							</tr>
							<tr>
							<td>demo1_4.c</td>
							<td>DemoFunc1_4</td>
							<td>Line5</td>
							<td>CWE125</td>
							</tr>
							<tr>
							<td>demo1_5.c</td>
							<td>DemoFunc1_5</td>
							<td>Line4</td>
							<td>CWE787</td>
							</tr>`;
		$("#reportTableBody").empty();
		$("#reportTableBody").append(addHTML);


		reportTable = $('#reportTable')
			.DataTable(
				{
					dom: "<'row'<'col-sm-12 col-md-6'l><'col-sm-12 col-md-6'f><'col-sm-6 col-md-3'B>><'row'<'col-sm-12'tr>><'row'<'col-sm-12 col-md-5'i><'col-sm-12 col-md-7'p>>",
					buttons: [{
						extend: 'excel',
						text: '导出',
						title: $("#codeDetailName").text(),
						sheetName: $("#codeDetailName").text(),
						className: 'btn btn-primary',
						exportOptions: {
							columns: [0, 1, 2, 3]
						}
					}]
					//,"scrollX": true
				});
		$buttons = $('.dt-buttons').hide();
		//reportTable.draw();
		$("#codeDetailModal").modal('show');
	})
});

$(function() {
	$(document).on("click", "#toExample2", function() {
		$("#codeDetailName").html("示例2 - 漏洞检测报告");

		if (reportTable != null) {
			reportTable.destroy();
		}
		var addHTML = `<tr>
							<td>demo2_1.c</td>
							<td>DemoFunc1_1</td>
							<td>Line26</td>
							<td>CWE122</td>
							</tr>
							<tr>
							<td>demo2_2.c</td>
							<td>DemoFunc2_1</td>
							<td>Line21</td>
							<td>CWE124</td>
							</tr>
							<tr>
							<td>demo2_3.c</td>
							<td>DemoFunc3_1</td>
							<td>Line26</td>
							<td>CWE121</td>
							</tr>`;
		$("#reportTableBody").empty();
		$("#reportTableBody").append(addHTML);


		reportTable = $('#reportTable')
			.DataTable(
				{
					dom: "<'row'<'col-sm-12 col-md-6'l><'col-sm-12 col-md-6'f><'col-sm-6 col-md-3'B>><'row'<'col-sm-12'tr>><'row'<'col-sm-12 col-md-5'i><'col-sm-12 col-md-7'p>>",
					buttons: [{
						extend: 'excel',
						text: '导出',
						title: $("#codeDetailName").text(),
						sheetName: $("#codeDetailName").text(),
						className: 'btn btn-primary',
						exportOptions: {
							columns: [0, 1, 2, 3]
						}
					}]
					//,"scrollX": true
				});
		$buttons = $('.dt-buttons').hide();
		//reportTable.draw();
		$("#codeDetailModal").modal('show');
	})
});

$(function() {
	$(document).on("click", "#toExample3", function() {
		$("#codeDetailName").html("示例3 - 漏洞检测报告");

		if (reportTable != null) {
			reportTable.destroy();
		}
		var addHTML = `<tr>
							<td>demo3_1.c</td>
							<td>DemoFunc3_1</td>
							<td>Line11</td>
							<td>CWE121</td>
							</tr>
							<tr>
							<td>demo3_2.c</td>
							<td>DemoFunc3_2</td>
							<td>Line19</td>
							<td>CWE123</td>
							</tr>`;
		$("#reportTableBody").empty();
		$("#reportTableBody").append(addHTML);


		reportTable = $('#reportTable')
			.DataTable(
				{
					dom: "<'row'<'col-sm-12 col-md-6'l><'col-sm-12 col-md-6'f><'col-sm-6 col-md-3'B>><'row'<'col-sm-12'tr>><'row'<'col-sm-12 col-md-5'i><'col-sm-12 col-md-7'p>>",
					buttons: [{
						extend: 'excel',
						text: '导出',
						title: $("#codeDetailName").text(),
						sheetName: $("#codeDetailName").text(),
						className: 'btn btn-primary',
						exportOptions: {
							columns: [0, 1, 2, 3]
						}
					}]
					//,"scrollX": true
				});
		$buttons = $('.dt-buttons').hide();
		//reportTable.draw();
		$("#codeDetailModal").modal('show');
	})
});

$(function() {
	$(document).on("click", "#toExample2", function() {
		$("#codeDetailExampleModal2").modal('show');
	})
});

$(function() {
	$(document).on("click", "#toExample3", function() {
		$("#codeDetailExampleModal3").modal('show');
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
		if (suffix == ".cpp" || suffix == ".c" || suffix == ".zip") {
			$("#codeFileName").val(filename);
			$("#codeUpload").attr("disabled", false);
		}
		else if (filesize / (1024 * 1024) > 50) {
			tonotification2("提示", "非常抱歉，文件大小限制在50MB以内。如需大量代码检测，请联络RISS实验室。");
			document.getElementById('codeAdd').value = '';
			$("#codeFileName").val('');
			$("#codeUpload").attr("disabled", true);
		}
		else {
			tonotification2("提示", "请选择.C/.CPP/.ZIP格式代码文件。");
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
			tonotification2("提示", "请选择 C / C++ 或存放于ZIP压缩包中的代码。");
		}
		else {

			var clickedBtn = $(this);
			clickedBtn.attr("disabled", true);
			clickedBtn.text("");
			clickedBtn.append(`<i class="anticon anticon-loading" style="margin-left:6px !important;"></i>`);

			$.ajax({
				url: "CodeDetectionS",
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
			url: "LoadACodeDetectS",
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
					$("#codeDetailName").html(data.codeInfo.codeName + " - 漏洞检测报告");
					$("#codeDetailModal").modal("show");
					//$("#toDetectReport").attr("href", data.codeInfo.finalSrc);
					//$("#toDetectReport").attr("download", data.codeInfo.codeName + " 漏洞检测报告");
					var addHTML;

					if (reportTable != null) {
						reportTable.destroy();
					}

					fetch(data.codeInfo.finalSrc)
						.then((response) => response.json())
						.then((json) => {
							console.log(json);
							for (var i = 0; i < json.length; i++) {
								addHTML += `<tr><td style="word-break:break-all;">` + json[i].file_name + `</td>` + `<td style="word-break:break-all;">` + json[i].function_name + `</td><td>-</td><td>-</td></tr>`;
							}
							$("#reportTableBody").empty();
							$("#reportTableBody").append(addHTML);


							reportTable = $('#reportTable')
								.DataTable(
									{
										dom: "<'row'<'col-sm-12 col-md-6'l><'col-sm-12 col-md-6'f><'col-sm-6 col-md-3'B>><'row'<'col-sm-12'tr>><'row'<'col-sm-12 col-md-5'i><'col-sm-12 col-md-7'p>>",
										buttons: [{
											extend: 'excel',
											text: '导出',
											title: $("#codeDetailName").text(),
											sheetName: $("#codeDetailName").text(),
											className: 'btn btn-primary',
											exportOptions: {
												columns: [0, 1, 2, 3]
											}
										}]
										//,	"scrollX": true
									});
							$buttons = $('.dt-buttons').hide();
							//reportTable.draw();
						}
						);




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
			url: "DeleteCodeDetectS",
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
		url: "LoadAllCodeDetectS",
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
				if (data.Codes[i].state == 2) {
					finishedNum++;
					state = `<span class="badge badge-success badge-style-light">已完成</span>`;
				}
				else if (data.Codes[i].state == 0 || data.Codes[i].state == 1) {
					analyzingNum++;
					state = `<span class="badge badge-warning badge-style-light">检测中</span>`;
					disabled = "disabled";
					detailsBtnI = `<i class="anticon anticon-loading" style="margin-right: -8px;"></i>`;
					refresh = `<a href="javascript:void(0);" class="m-r-xxs refreshCode" style="vertical-align: middle; float: right;"> <i class="material-icons">refresh</i></a>`;
				}
				else {
					state = `<button class="badge btn-danger btn-style-light badge-danger badge-style-light" data-bs-container="body" data-bs-toggle="popover" data-bs-trigger="focus" data-bs-placement="top" data-bs-content="未知错误" data-bs-original-title="" title="">检测失败</button>`;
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