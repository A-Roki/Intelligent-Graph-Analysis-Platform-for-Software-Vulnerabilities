/**
 * 
 */

$("#datasets-li").addClass("active-page");
$("#datasets-a").addClass("active");


function filterColumn(i) {
	$('#data-table').DataTable().column(i).search(
		$('#col' + i + '_filter').val()).draw();
};
function current() {
	var d = new Date(), nowtime = '';
	nowtime += d.getFullYear() + '年'; //获取当前年份 
	nowtime += d.getMonth() + 1 + '月'; //获取当前月份（0——11） 
	nowtime += d.getDate() + '日';
	nowtime += d.getHours() + '时';
	nowtime += d.getMinutes() + '分';
	nowtime += d.getSeconds() + '秒';
	return nowtime;
};


$(document)
	.ready(
		function() {

			var table = $('#data-table')
				.DataTable(
					{
						ajax: {
							url: "LoadAllVulGithubDataS",
							dataType: "json",
							type : "post"
						},
						columns: [
							{
								"data": "cveID"
							},
							
							{
								"data": "cweID"
							},
							{
								"data": "aC",
								render: function(
									data, type,
									row, meta) {
									if (type === 'display' || type === 'filter') {
										if(data == null || data == "")
										{
											return '<span class="badge badge-style-light rounded-pill badge-light text-dark">-</span>';
										}
										else if (data.toLowerCase() == "low") {
											return '<span class="badge badge-style-light rounded-pill badge-info">低</span>';
										} else if (data.toLowerCase() == "medium") {
											return '<span class="badge badge-style-light rounded-pill badge-warning">中</span>';
										} else if (data.toLowerCase() == "high") {
											return '<span class="badge badge-style-light rounded-pill badge-danger">高</span>';
										}
										else {
											return '<span class="badge badge-style-light rounded-pill badge-light text-dark">-</span>';
										}
									}
									return data;
								}
							},
							{
								"data": "cI",
								render: function(
									data, type,
									row, meta) {
									if (type === 'display' || type === 'filter') {
										if(data == null || data == "")
										{
											return '<span class="badge badge-style-light rounded-pill badge-light text-dark">-</span>';
										}
										else if (data.toLowerCase() == "none") {
											return '<span class="badge badge-style-light rounded-pill badge-info">无影响</span>';
										} else if (data.toLowerCase() == "partial") {
											return '<span class="badge badge-style-light rounded-pill badge-warning">部分影响</span>';
										} else if (data.toLowerCase() == "complete") {
											return '<span class="badge badge-style-light rounded-pill badge-danger">完全影响</span>';
										}
										else {
											return '<span class="badge badge-style-light rounded-pill badge-light text-dark">-</span>';
										}
									}
									return data;
								}
							},
							{
								"data": "iI",
								render: function(
									data, type,
									row, meta) {
									if (type === 'display' || type === 'filter') {
										if(data == null || data == "")
										{
											return '<span class="badge badge-style-light rounded-pill badge-light text-dark">-</span>';
										}
										else if (data.toLowerCase() == "none") {
											return '<span class="badge badge-style-light rounded-pill badge-info">无影响</span>';
										} else if (data.toLowerCase() == "partial") {
											return '<span class="badge badge-style-light rounded-pill badge-warning">部分影响</span>';
										} else if (data.toLowerCase() == "complete") {
											return '<span class="badge badge-style-light rounded-pill badge-danger">完全影响</span>';
										}
										else {
											return '<span class="badge badge-style-light rounded-pill badge-light text-dark">-</span>';
										}
									}
									return data;
								}
							},
							{
								"data": "score",
								render: function(
									data, type,
									row, meta) {
									if (type === 'display' || type === 'filter') {
										if (data == null || data == "" || data == "0.0") {
											return '<span class="badge badge-style-light rounded-pill badge-dark">' + '-' + '</span>';
										}
										else {
											return '<span class="badge badge-style-light rounded-pill badge-dark">' + data + '</span>';
										}

									}
									return data;
								}
							},
							{
								"data": "uD"
							},
							{
								"data": "vC"
							},
							{
								"data": "lang",
								"visible":false
							},
							{
								"data": "pro"
							},{
								"data": "cvePage",
								render: function(
									data, type,
									row, meta) {
									if (type === 'display' || type === 'filter') {
										if(data == null || data == "")
										{
											return '';
										}
										
										else {
											return '<a href="'+data+'" role="button" aria-expanded="false" target="_blank"><i class="material-icons-outlined"><span class="material-icons-two-tone">link</span></i></a>';
										}
									}
									return data;
								}
							}],
						dom: "<'row'<'col-sm-12 col-md-6'l><'col-sm-12 col-md-6'f><'col-sm-6 col-md-3'B>><'row'<'col-sm-12'tr>><'row'<'col-sm-12 col-md-5'i><'col-sm-12 col-md-7'p>>",
						columnDefs: [{
							"targets": [10],
							"searchable": false
						}, {
							"targets": [7,8,9,10],
							"orderable": false
						}],
						buttons: [
							{
								extend: 'excel',
								text: '导出',
								title: current()
									+ "导出的漏洞数据",
								className: 'btn btn-primary',
								exportOptions: {
									columns: [0,
										1,2, 3, 4, 5,6,7,8,9]
								}
							}, 'columnsToggle'],
						language: {
							select: {
								rows: {
									_: "  已选中 %d 行",
									0: ""
								}
							},
							emptyTable: "暂无收录漏洞"
						}
						 ,
						order: [[ 6, 'desc' ]] 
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


