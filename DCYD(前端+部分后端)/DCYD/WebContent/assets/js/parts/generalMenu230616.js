/**
 * 
 */

var errorNotification = `登录超时，请重新登录后再试。`;
var dataErrorNotification = `非常抱歉，当前服务不可用，请稍后再试或联络技术支持。`;

var addMenu = `
					<ul class="accordion-menu">
					<li class="sidebar-title">工作台</li>
					<li id="dashboard-li"><a id="dashboard-a" href="dashboard.jsp">
							<i class="material-icons-two-tone">dashboard</i>概览
					</a></li>
					
					<li class="sidebar-title">数据标注</li>
					
					<li id="datasets-li"><a id="datasets-a" href="datasets.jsp"> <i
							class="material-icons-two-tone">source</i>漏洞数据库
					</a></li>
					<li id="knowledge-graph-li"><a id="knowledge-graph-a" href="knowledge-graph.jsp"> <i
							class="material-icons-two-tone">bubble_chart</i>漏洞知识图谱
					</a></li>
					<li id="task-distribution-li"><a id="task-distribution-a" href="task-distribution.jsp"> <i
							class="material-icons-two-tone">outbox</i>任务分发
					</a></li>
					<li id="all-tasks-li"><a id="all-tasks-a" href="all-tasks.jsp"> <i
							class="material-icons-two-tone">all_inbox</i>所有任务
					</a></li>
					
					<li class="sidebar-title">代码分析</li>
					
					<li id="code-analysis-li"><a id="code-analysis-a" href="code-analysis.jsp"> <i
							class="material-icons-two-tone">integration_instructions</i>代码分析
					</a></li>
					<li id="detection-li"><a id="detection-a" href="detection.jsp"> <i
							class="material-icons-two-tone">bug_report</i>漏洞检测
					</a></li>
					<li id="diagnosis-li"><a id="diagnosis-a" href="diagnosis.jsp"> <i
							class="material-icons-two-tone">healing</i>漏洞诊断
					</a></li>
					
					<li class="sidebar-title">统计</li>
					
					<li id="analytics-li"><a id="analytics-a" href="analytics.jsp"> <i
							class="material-icons-two-tone">analytics</i>统计
					</a></li>
					
					<li class="sidebar-title">团队</li>
					<li id="members-li"><a id="members-a" href="members.jsp"> <i class="material-icons-two-tone">groups</i>团队成员
					</a></li>
					<li class="sidebar-title">日志</li>
					<li id="log-li"><a href=""> <i class="material-icons-two-tone">content_paste</i>所有日志
							<i class="material-icons has-sub-menu">keyboard_arrow_right</i>
					</a>
						<ul class="sub-menu">
							<li><a id="log-login-a" href="log-login.jsp">登录日志</a></li>
							<li><a id="log-opreation-a" href="log-opreation.jsp">操作日志</a></li>
						</ul></li>
				</ul>`;
$(".app-menu").empty();
$(".app-menu").append(addMenu);

var helpDropdownHTML = `<a class="dropdown-item"
											href="mailto:lilibojsi@126.com?subject=关于洞察有道">
												<h5 class="dropdown-item-title">
													需要协助？ <span class="badge badge-info">测试版本</span> <span
														class="hidden-helper-text">联系开发者<i
														class="material-icons">keyboard_arrow_right</i></span>
												</h5> <span class="dropdown-item-description">联系开发者获取帮助。 </span>
										</a>`;
$("#helpDropdown-li").empty();
$("#helpDropdown-li").append(helpDropdownHTML);


if ($.cookie("UserName") != null) {
	$(".user-info-text").prepend($.cookie("UserName"));
}
else {
	$(".user-info-text").prepend("请重新登录");
}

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