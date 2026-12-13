$('title').text('驭码——基于混合人工智能的软件漏洞智能检测平台');
$(".titleText").text('驭码——基于混合人工智能的软件漏洞智能检测平台');

function tonotification(content){
		var toastHTML = `
			<div class="toast align-items-center text-white bg-primary border-0 m-b-xs" role="alert" aria-live="assertive" aria-atomic="true">
		    <div class="d-flex">
		        <div class="toast-body">
		        	`+content+`
		        </div>
		        <button type="button" class="btn-close me-2 m-auto" data-bs-dismiss="toast" aria-label="Close"></button>
		    </div>
		</div>`
        $('#notification-toast').append(toastHTML)
        $('#notification-toast .toast').toast('show');
        setTimeout(function(){ 
            $('#notification-toast .toast:first-child').remove();
        }, 3500);
	};

function tonotification2(title,content){
		var toastHTML = `
			<div class="toast m-b-xs" role="alert" aria-live="assertive" aria-atomic="true">
    <div class="toast-header">
        <img src="assets/images/RISS_ICON.png" class="rounded me-2" height="20" width="20" alt="...">
        <strong class="me-auto">`+title+`</strong>
        <small>现在</small>
        <button type="button" class="btn-close" data-bs-dismiss="toast" aria-label="Close"></button>
    </div>
    <div class="toast-body">
        `+content+`
    </div>
</div>`
        $('#notification-toast').append(toastHTML)
        $('#notification-toast .toast').toast('show');
        setTimeout(function(){ 
            $('#notification-toast .toast:first-child').remove();
        }, 3500);
	}
	