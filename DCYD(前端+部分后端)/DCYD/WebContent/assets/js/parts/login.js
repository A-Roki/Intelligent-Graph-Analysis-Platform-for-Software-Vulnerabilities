/**
 * ©洞察有道
 */

$(document).ready(function() {
	if($.cookie("AuthToken")!=null)
	{
		window.location.replace("dashboard.jsp");
	}
});

$(function(){
    	$("#login")
		.click(
				function() {
					if($("#userName").val() == "")
						{
						tonotification("请输入用户名。");
						}
					else if($("#signInPassword").val() == "")
						{
						tonotification("请输入密码。");
						}
					else
						{
						var clickedBtn = $("#login");
						clickedBtn.attr("disabled", true);
						clickedBtn.text("");
						clickedBtn.append(`<i class="anticon anticon-loading" style="margin-left:6px !important;"></i>`);
						$.ajax({
							url : "LoginS",
							data : {
								"phoneNum" : $("#userName").val(),
								"pwd" : $("#signInPassword").val()
							},
							type : "post",
							async : false,
							dataType : "json",
							success : function(data) {
								clickedBtn.attr("disabled", false);
								clickedBtn.text("登录");
								if (data.ReturnCode == 'Logined') {
									$.cookie('AuthToken', data.AuthToken);
									$.cookie('UserName', data.UserName);
									window.location.replace("dashboard.jsp")
								} else if (data.ReturnCode == 'NotExist') {
									tonotification("您的密码与手机号码不匹配，请重试。");
								} else if (data.ReturnCode == 'TooMuch')
									{
									tonotification("您的登录尝试次数过多，为了您的账号安全，请于明日重试或联络技术支持。");
									}
							},
							error : function() {
								clickedBtn.attr("disabled", false);
								clickedBtn.text("登录");
								tonotification("非常抱歉！当前服务异常，请重试或联络技术支持。[WEBx001]");
							}
						});
						}
				});
    });
    
    $(function() {
		$(document).on("click", "#loginbywechat", function() {
			tonotification("抱歉，微信登录尚未启用。");
		})
	});
    