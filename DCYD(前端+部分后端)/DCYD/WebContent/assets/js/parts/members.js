/**
 * 
 */

$("#members-li").addClass("active-page");
$("#members-a").addClass("active");

var activeflag, IDin;

$(document)
	.ready(
		function() {
			$('.toselect').select2();

			$
				.ajax({
					url: "LoadAllOrgS",
					type: "post",
					dataType: "json",
					data: {
						"orgType": 100
					},
					error: function() {
						tonotification2("错误", errorNotification);
					},
					success: function(data) {
						console.log(data);
						for (var i = 0; i < data.Orgs.length; i++) {
							/*
							$("#col3_filter")
									.append(
											"<option value='"+data[i].orgName+"'>"
													+ data[i].orgName
													+ "</option>");*/
							$("#addAccountBranch")
								.append(
									"<option value='" + data.Orgs[i].orgID + "'>"
									+ data.Orgs[i].orgName
									+ "</option>");
						}
					}
				});


			var table = $('#data-table')
				.DataTable(
					{
						ajax: {
							url: "LoadAllUserS",
							dataType: "json",
							type: "post"
						},
						columns: [
							{
								"data": "sysPhone"
							},
							{
								"data": "sysName"
							},
							{
								"data": "sysType",
								render: function(
									data, type,
									row, meta) {
									if (type === 'display') {
										if (data == "管理员") {
											return '<span class="badge badge-style-light rounded-pill badge-danger">管理员</span>';
										} else if (data == "教师") {
											return '<span class="badge badge-style-light rounded-pill badge-primary">教师</span>';
										} else if (data == "学生") {
											return '<span class="badge badge-style-light rounded-pill badge-info">学生</span>';
										} else if (data == "企业") {
											return '<span class="badge badge-style-light rounded-pill badge-warning">企业</span>';
										}
									}
									return data;
								}
							},
							{
								"data": "orgName"
							},
							{
								"data": "sysDept"
							},
							{
								"data": "sysAva",
								render: function(
									data, type,
									row, meta) {
									if (type === 'display') {
										if (data == 1) {
											return '<span class="badge badge-style-light rounded-pill badge-success">正常</span>';
										} else if (data == 0) {
											return '<span class="badge badge-style-light rounded-pill badge-danger">禁用</span>';
										}
									} else if (type === 'filter') {
										if (data == 1) {
											return '正常';
										} else if (data == 0) {
											return '禁用';
										}
									}
									return data;
								}
							},
							{
								"orderable": false,
								"data": null,
								render: function(
									data, type,
									row, meta) {
									if (type === 'display') {
										if (data.sysAva == 1) {
											return '<a sysID="' + data.sysID + '" class="tonotactive" role="button" aria-expanded="false"><i class="material-icons-outlined"><span class="material-icons-two-tone">do_not_disturb_on</span></i></a>';
										} else {
											return '<a sysID="' + data.sysID + '" class="toactive" role="button" aria-expanded="false"><i class="material-icons-outlined"><span class="material-icons-two-tone">refresh</span></i></a>';
										}

									} else {
										return null;
									}
								}
							}],
						dom: "<'row'<'col-sm-12 col-md-6'l><'col-sm-12 col-md-6'f><'col-sm-6 col-md-3'B>><'row'<'col-sm-12'tr>><'row'<'col-sm-12 col-md-5'i><'col-sm-12 col-md-7'p>>",
						columnDefs: [{
							"targets": [6],
							"searchable": false
						}],
						buttons: [
							{
								extend: 'excel',
								text: '导出',
								title: $.cookie("UserName")
									+ "于"
									+ current()
									+ "导出的团队成员数据",
								className: 'btn btn-primary',
								exportOptions: {
									columns: [0,
										1, 2, 3, 4, 5]
								}
							}, 'columnsToggle'],
						language: {
							select: {
								rows: {
									_: "  已选中 %d 行",
									0: ""
								}
							}/*,
													emptyTable : "加载中…"
													*/
						}
						/* ,
						order: [[ 1, 'asc' ]] */
					});
			var $buttons = $('.dt-buttons').hide();
			$('#exportbtn').on('click', function() {
				var btnClass = ".buttons-excel";
				if (btnClass)
					$buttons.find(btnClass).click();
			});
			$("#data-table").wrapAll(
				"<div style='overflow-x:auto'>");

		});

$(function() {
	$(document).on("click", "#addAccount", function() {
		$("#addAccountModal").modal('show');
		$(".addFormInput").val("");
	})
});

$(function() {
	$(document)
		.on(
			"click",
			"#addSubmit",
			function() {
				if (!(/^1[3456789]\d{9}$/.test($("#addTEL")
					.val()))) {
					tonotification2("错误", "请填写中国大陆11位手机号码。")
				} else if ($("#addName").val().trim() == "") {
					tonotification2("错误", "请填写姓名。")
				} else if ($("#addName").val().trim().length > 15) {
					tonotification2("错误", "请调整姓名，限15字以内。")
				} else if ($("#addType").val().trim() == "") {
					tonotification2("错误", "请选择身份。")
				} else if ($("#addAccountBranch").val().trim() == "") {
					tonotification2("错误", "请选择所在单位")
				} else if ($("#addDept").val().trim() == "") {
					tonotification2("错误", "请填写所属部门。")
				} else {
					$("#addSubmit-icon").hide();
					$("#addSubmit-loading").show();
					$("#addSubmit").attr('disabled', true);
					$
						.ajax({
							url: "AddAnAccountS",
							type: "post",
							dataType: "json",
							data: {
								"addTEL": $("#addTEL")
									.val().trim(),
								"addName": $("#addName")
									.val().trim(),
								"addDept": $("#addDept")
									.val().trim(),
								"addAccountBranch": $(
									"#addAccountBranch")
									.val().trim(),
								"addType": $(
									"#addType")
									.val().trim()
							},
							error: function() {
								tonotification2("错误", errorNotification);
								$("#addSubmit-icon").show();
								$("#addSubmit-loading")
									.hide();
								$("#addSubmit").attr(
									'disabled', false);
							},
							success: function(data) {
								$("#addSubmit-icon").show();
								$("#addSubmit-loading")
									.hide();
								$("#addSubmit").attr(
									'disabled', false);
								if (data.ResultCode == "REPEAT") {
									tonotification2("错误", "非常抱歉，该手机号码已存在，无法重复新增。");

								}
								else if (data.ResultCode != "SUCCESS") {
									tonotification2("错误", dataErrorNotification);
								}
								else {
									tonotification2("提示", "团队成员账号已新增。");
									$('#data-table')
										.DataTable()
										.clear().draw();
									$('#data-table')
										.DataTable().ajax
										.reload();
									$("#addAccountModal")
										.modal('hide');
								}
							}
						});
				}
			})
});

$(function() {
	$(document).on("click", ".toactive", function() {
		IDin = $(this).attr("sysId");
		activeflag = 1;
		$("#activeCheckModal").modal('show');
		$(".activeCheckControl").html("");
		$("#activeCheckModalLabel").html("确认启用账号");
		$("#activeAlert").html("所选账号将重新启用。");
	})
});

$(function() {
	$(document).on("click", ".tonotactive", function() {
		IDin = $(this).attr("sysId");
		activeflag = 0;
		$("#activeCheckModal").modal('show');
		$(".activeCheckControl").html("");
		$("#activeCheckModalLabel").html("确认禁用账号");
		$("#activeAlert").html("所选账号将被禁用。");
	})
});

$(function() {
	$(document).on("click", "#activeSubmit", function() {

		$("#activeSubmit-icon").hide();
		$("#activeSubmit-loading").show();
		$("#activeSubmit").attr('disabled', true);

		$.ajax({
			url: "AdjustAccountAvaS",
			type: "post",
			dataType: "json",
			data: {
				"targetID": IDin,
				"activeflag": activeflag
			},
			error: function() {
				tonotification2("错误", errorNotification);
				$("#activeSubmit-icon").show();
				$("#activeSubmit-loading")
					.hide();
				$("#activeSubmit").attr(
					'disabled', false);
			},
			success: function(data) {
				console.log(data);
				$("#activeSubmit-icon").show();
				$("#activeSubmit-loading")
					.hide();
				$("#activeSubmit").attr(
					'disabled', false);
				if (data.ResultCode != "SUCCESS") {
					tonotification2("错误", dataErrorNotification);
				} else {
					tonotification2("提示", "账号状态变更成功。");
					$('#data-table').DataTable().clear().draw();
					$('#data-table').DataTable().ajax.reload();
					$("#activeCheckModal").modal('hide');
				}
			}
		});
	})
});


/*
		$('input.column_filter').on('keyup click', function() {
			filterColumn($(this).parents('div').attr('data-column'));
		});*/